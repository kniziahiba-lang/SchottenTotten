package com.schottenTotten.controller;

import com.schottenTotten.ai.JoueurIA;
import com.schottenTotten.ai.StrategieAleatoire;
import com.schottenTotten.controller.JeuFactory.Variante;
import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Couleur;
import com.schottenTotten.model.Joueur;
import com.schottenTotten.model.Pioche;
import com.schottenTotten.view.VueConsole;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public final class Jeu {
    private static final int NOMBRE_BORNES = 9;

    private final Variante variante;
    private final Joueur[] joueurs;
    private final VueConsole vue;
    private final RegleDuJeu regles = new RegleDuJeu();
    private final List<BorneJeu> bornes = new ArrayList<>();
    private final List<Carte> defausse = new ArrayList<>();
    private final Pioches pioches;
    private final int[] tactiquesJouees = new int[2];
    private final boolean[] jokerJoue = new boolean[2];
    private boolean lance;

    Jeu(Variante variante, Joueur joueur1, Joueur joueur2, VueConsole vue) {
        this.variante = Objects.requireNonNull(variante, "Il faut une variante.");
        this.vue = Objects.requireNonNull(vue, "Il faut une vue.");
        if (joueur1 == null || joueur2 == null || joueur1 == joueur2) {
            throw new IllegalArgumentException("Deux joueurs distincts sont nécessaires.");
        }
        for (Joueur joueur : List.of(joueur1, joueur2)) {
            if (!joueur.getMain().isEmpty() || joueur.getNombreBornesGagnees() > 0) {
                throw new IllegalArgumentException("Utilise des joueurs neufs pour cette partie.");
            }
        }
        joueurs = new Joueur[] {joueur1, joueur2};
        pioches = new Pioches(variante == Variante.TACTIQUE);
        for (int i = 1; i <= NOMBRE_BORNES; i++) {
            bornes.add(new BorneJeu(i));
        }
    }

    public static void main(String[] args) {
        VueConsole vue = new VueConsole();
        try {
            vue.afficherMessage("1 - Classique\n2 - Tactique\n3 - Expert");
            Variante variante = Variante.values()[vue.demanderEntier("Variante : ", 1, 3) - 1];
            Joueur joueur1 = configurerJoueur(vue, 1);
            Joueur joueur2 = configurerJoueur(vue, 2);
            int premier = vue.demanderEntier("Qui commence (1 ou 2) ? ", 1, 2);
            JeuFactory.creer(variante, joueur1, joueur2, vue).jouer(premier);
        } catch (IllegalStateException e) {
            vue.afficherErreur(e.getMessage());
        }
    }

    private static Joueur configurerJoueur(VueConsole vue, int numero) {
        String nom = vue.demanderNomJoueur(numero);
        int type = vue.demanderEntier("Type (1 : humain, 2 : IA aléatoire) : ", 1, 2);
        return type == 1 ? new Joueur(nom) : new JoueurIA(nom, new StrategieAleatoire());
    }

    /** Joue la partie et renvoie le vainqueur, ou null en cas de match nul. */
    public Joueur jouer(int premierJoueur) {
        if (premierJoueur < 1 || premierJoueur > 2) {
            throw new IllegalArgumentException("Le premier joueur doit être 1 ou 2.");
        }
        if (lance) {
            throw new IllegalStateException("Cette partie a déjà commencé.");
        }
        lance = true;
        distribuer();
        int passes = 0;
        int cote = premierJoueur - 1;
        while (passes < 2) {
            Joueur joueur = joueurs[cote];
            vue.afficherTour(joueur);
            afficherPlateau();
            int avant = joueur.getNombreBornesGagnees();
            if (variante == Variante.EXPERT && revendiquer(cote)) {
                return terminer(joueur);
            }

            List<Coup> coups = Coup.lister(joueur, cote, bornes,
                    variante == Variante.TACTIQUE && tactiquesJouees[cote] <= tactiquesJouees[1 - cote],
                    jokerJoue[cote], pioches.totalRestant());
            if (!(joueur instanceof JoueurIA)) {
                vue.afficherMain(joueur);
            }
            Coup coup = choisir(joueur, coups, "Coup à jouer", Coup::description);
            if (!coup.estPasse()) {
                appliquer(cote, coup);
            }
            vue.afficherMessage(joueur.getNom() + " — " + coup.description());

            if (variante != Variante.EXPERT && revendiquer(cote)) {
                return terminer(joueur);
            }
            if (coup.estPasse() && joueur.getNombreBornesGagnees() == avant) {
                passes++;
            } else {
                passes = 0;
            }
            if (!coup.estPasse() && joueur.getMain().size() < tailleMain()) {
                piocherSiPossible(joueur);
            }
            cote = 1 - cote;
        }
        return terminer(null);
    }

    private void distribuer() {
        for (int i = 0; i < tailleMain(); i++) {
            for (Joueur joueur : joueurs) {
                pioches.piocher(joueur, Pioches.Type.CLAN);
            }
        }
    }

    private int tailleMain() {
        return variante == Variante.TACTIQUE ? 7 : 6;
    }

    private void appliquer(int cote, Coup coup) {
        Joueur joueur = joueurs[cote];
        Carte carte = joueur.jouerCarte(coup.indexMain());
        if (!(carte instanceof CarteTactique tactique)) {
            coup.cible().poser(cote, carte);
            return;
        }
        tactiquesJouees[cote]++;
        switch (tactique.type()) {
            case JOKER, ESPION, PORTE_BOUCLIER -> {
                if (tactique.type() == CarteTactique.Type.JOKER) {
                    jokerJoue[cote] = true;
                }
                coup.cible().poser(cote, carte);
            }
            case COLIN_MAILLARD, COMBAT_DE_BOUE -> coup.cible().ajouterMode(tactique);
            case CHASSEUR_DE_TETE -> {
                chasseurDeTete(joueur);
                defausse.add(tactique);
            }
            case STRATEGE, BANSHEE, TRAITRE -> {
                int source = tactique.type() == CarteTactique.Type.STRATEGE ? cote : 1 - cote;
                Carte deplacee = coup.origine().retirer(source, coup.indexSource());
                if (coup.cible() == null) {
                    defausse.add(deplacee);
                } else {
                    coup.cible().poser(cote, deplacee);
                }
                defausse.add(tactique);
            }
        }
    }

    private void chasseurDeTete(Joueur joueur) {
        for (int i = 0; i < 3; i++) {
            piocherSiPossible(joueur);
        }
        for (int i = 0; i < 2; i++) {
            Carte carte = choisir(joueur, joueur.getMain(), "Carte à mettre au fond de sa pioche",
                    Carte::toString);
            pioches.remettreAuFond(joueur.jouerCarte(joueur.getMain().indexOf(carte)));
        }
    }

    private void piocherSiPossible(Joueur joueur) {
        List<Pioches.Type> disponibles = pioches.disponibles();
        if (!disponibles.isEmpty()) {
            Pioches.Type type = choisir(joueur, disponibles, "Pioche", Pioches.Type::toString);
            pioches.piocher(joueur, type);
        }
    }

    private boolean revendiquer(int cote) {
        Joueur joueur = joueurs[cote];
        List<Carte> clansNonVisibles = clansNonVisibles();
        List<BorneJeu> revendicables = new ArrayList<>();
        for (BorneJeu borne : bornes) {
            if (regles.peutRevendiquer(borne, cote, clansNonVisibles)) {
                revendicables.add(borne);
            }
        }
        while (!revendicables.isEmpty()) {
            int index = 0;
            if (!(joueur instanceof JoueurIA)) {
                for (int i = 0; i < revendicables.size(); i++) {
                    vue.afficherMessage((i + 1) + " - Borne " + revendicables.get(i).numero());
                }
                index = vue.demanderEntier("Borne à revendiquer (0 : terminer) : ",
                        0, revendicables.size()) - 1;
                if (index < 0) {
                    break;
                }
            }
            BorneJeu borne = revendicables.remove(index);
            borne.attribuer(joueur);
            vue.afficherMessage(joueur.getNom() + " remporte la borne " + borne.numero() + ".");
            if (regles.verifierVictoire(joueur, bornes)) {
                return true;
            }
        }
        return false;
    }

    private List<Carte> clansNonVisibles() {
        boolean[] visibles = new boolean[Couleur.values().length * 9];
        for (BorneJeu borne : bornes) {
            marquerClansVisibles(borne.cartes(0), visibles);
            marquerClansVisibles(borne.cartes(1), visibles);
        }
        marquerClansVisibles(defausse, visibles);

        // Le paquet théorique exclut seulement les cartes publiques, y compris les défausses.
        Pioche theorique = new Pioche();
        List<Carte> nonVisibles = new ArrayList<>();
        for (Carte carte = theorique.piocher(); carte != null; carte = theorique.piocher()) {
            if (!visibles[RegleDuJeu.code(carte)]) {
                nonVisibles.add(carte);
            }
        }
        return nonVisibles;
    }

    private void marquerClansVisibles(List<Carte> cartes, boolean[] visibles) {
        for (Carte carte : cartes) {
            if (!(carte instanceof CarteTactique)) {
                visibles[RegleDuJeu.code(carte)] = true;
            }
        }
    }

    private <T> T choisir(Joueur joueur, List<T> options, String message, Function<T, String> decrire) {
        if (options.size() == 1) {
            return options.get(0);
        }
        if (joueur instanceof JoueurIA ia) {
            T choix = ia.choisirParmi(options);
            if (!options.contains(choix)) {
                throw new IllegalStateException("La stratégie a choisi une option invalide.");
            }
            return choix;
        }
        for (int i = 0; i < options.size(); i++) {
            vue.afficherMessage((i + 1) + " - " + decrire.apply(options.get(i)));
        }
        return options.get(vue.demanderEntier(message + " : ", 1, options.size()) - 1);
    }

    private void afficherPlateau() {
        List<List<Carte>> cartes1 = new ArrayList<>();
        List<List<Carte>> cartes2 = new ArrayList<>();
        List<String> proprietaires = new ArrayList<>();
        for (BorneJeu borne : bornes) {
            cartes1.add(borne.cartes(0));
            cartes2.add(borne.cartes(1));
            proprietaires.add(borne.gagnant() == null ? null : borne.gagnant().getNom());
        }
        vue.afficherPlateau(joueurs[0], joueurs[1], cartes1, cartes2, proprietaires);
        for (BorneJeu borne : bornes) {
            if (!borne.modes().isEmpty()) {
                vue.afficherMessage("Borne " + borne.numero() + " — " + borne.modes());
            }
        }
        if (variante == Variante.TACTIQUE) {
            vue.afficherMessage("Défausse : " + defausse);
        }
    }

    private Joueur terminer(Joueur gagnant) {
        afficherPlateau();
        if (gagnant == null) {
            vue.afficherMessage("Match nul : deux passes consécutives sans revendication.");
        } else {
            vue.afficherGagnant(gagnant);
        }
        return gagnant;
    }
}



