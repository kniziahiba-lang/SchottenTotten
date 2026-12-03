package com.schottenTotten.controller;

import com.schottenTotten.model.Borne;
import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Combinaison;
import com.schottenTotten.model.Couleur;
import com.schottenTotten.model.Joueur;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RegleDuJeu {
    public enum TypeCombinaison {
        SUITE_COULEUR(5), BRELAN(4), COULEUR(3), SUITE(2), SOMME(1);

        private final int force;

        TypeCombinaison(int force) {
            this.force = force;
        }

        public int getForce() {
            return force;
        }
    }

    public TypeCombinaison determinerType(Combinaison combinaison) {
        if (combinaison == null) {
            throw new IllegalArgumentException("La combinaison ne peut pas être nulle.");
        }
        return TypeCombinaison.valueOf(combinaison.getType().name());
    }

    public int comparerCombinaisons(Combinaison premiere, Combinaison seconde) {
        determinerType(premiere);
        determinerType(seconde);
        return premiere.comparer(seconde);
    }

    boolean peutRevendiquer(BorneJeu borne, int cote, List<Carte> clansNonVisibles) {
        if (borne.gagnant() != null || !borne.complete(cote)) {
            return false;
        }
        int autreCote = 1 - cote;
        int score = scoreFormationComplete(borne, cote);
        if (borne.complete(autreCote)) {
            int autreScore = scoreFormationComplete(borne, autreCote);
            return score > autreScore || (score == autreScore
                    && borne.ordreCompletion(cote) < borne.ordreCompletion(autreCote));
        }
        // Une égalité future laisse la borne au côté qui l'a déjà complétée.
        return !peutBattre(new ArrayList<>(borne.cartes(autreCote)), clansNonVisibles,
                0, borne.capacite(), borne.colinMaillard(), score);
    }

    private int scoreFormationComplete(BorneJeu borne, int cote) {
        List<Carte> cartes = borne.cartes(cote);
        if (cartes.size() == 3 && !borne.colinMaillard()
                && cartes.stream().noneMatch(CarteTactique.class::isInstance)) {
            Combinaison combinaison = new Combinaison(cartes);
            return 100 * combinaison.getType().getForce() + combinaison.getSomme();
        }
        return meilleurScore(cartes, borne.colinMaillard(), 0, 0, new int[cartes.size()]);
    }

    private boolean peutBattre(List<Carte> formation, List<Carte> disponibles, int debut,
            int capacite, boolean sommeSeule, int score) {
        int manque = capacite - formation.size();
        if (manque == 0) {
            return meilleurScore(formation, sommeSeule, 0, 0, new int[capacite]) > score;
        }
        for (int i = debut; i <= disponibles.size() - manque; i++) {
            formation.add(disponibles.get(i));
            boolean bat = peutBattre(formation, disponibles, i + 1, capacite, sommeSeule, score);
            formation.remove(formation.size() - 1);
            if (bat) {
                return true;
            }
        }
        return false;
    }

    // Une carte Clan est codée par (couleur * 9 + valeur - 1).
    private int meilleurScore(List<Carte> cartes, boolean sommeSeule, int index,
            int somme, int[] formation) {
        if (index == cartes.size()) {
            return sommeSeule ? somme : 100 * force(formation) + somme;
        }
        Carte carte = cartes.get(index);
        if (!(carte instanceof CarteTactique tactique)) {
            formation[index] = code(carte);
            return meilleurScore(cartes, sommeSeule, index + 1, somme + carte.getValeur(), formation);
        }

        int min = tactique.type() == CarteTactique.Type.ESPION ? 7 : 1;
        int max = switch (tactique.type()) {
            case ESPION -> 7;
            case PORTE_BOUCLIER -> 3;
            case JOKER -> 9;
            default -> throw new IllegalArgumentException("Cette tactique ne forme pas une troupe.");
        };
        int meilleur = 0;
        for (Couleur couleur : Couleur.values()) {
            for (int valeur = min; valeur <= max; valeur++) {
                formation[index] = couleur.ordinal() * 9 + valeur - 1;
                meilleur = Math.max(meilleur,
                        meilleurScore(cartes, sommeSeule, index + 1, somme + valeur, formation));
            }
        }
        return meilleur;
    }

    static int code(Carte carte) {
        return carte.getCouleur().ordinal() * 9 + carte.getValeur() - 1;
    }

    private int force(int[] formation) {
        int[] valeurs = new int[formation.length];
        int couleur = formation[0] / 9;
        boolean memeCouleur = true;
        boolean memeValeur = true;
        for (int i = 0; i < formation.length; i++) {
            valeurs[i] = formation[i] % 9;
            memeCouleur &= formation[i] / 9 == couleur;
            memeValeur &= valeurs[i] == valeurs[0];
        }
        Arrays.sort(valeurs);
        boolean suite = true;
        for (int i = 1; i < valeurs.length; i++) {
            suite &= valeurs[i] == valeurs[0] + i;
        }
        if (suite && memeCouleur) {
            return TypeCombinaison.SUITE_COULEUR.getForce();
        }
        if (memeValeur) {
            return TypeCombinaison.BRELAN.getForce();
        }
        if (memeCouleur) {
            return TypeCombinaison.COULEUR.getForce();
        }
        return suite ? TypeCombinaison.SUITE.getForce() : TypeCombinaison.SOMME.getForce();
    }

    public boolean verifierVictoire(Joueur joueur, List<? extends Borne> bornes) {
        if (joueur == null || bornes == null) {
            throw new IllegalArgumentException("Le joueur et les bornes sont obligatoires.");
        }
        int total = 0;
        int consecutives = 0;
        for (Borne borne : bornes) {
            if (borne instanceof BorneJeu borneJeu && borneJeu.gagnant() == joueur) {
                total++;
                if (++consecutives == 3 || total == 5) {
                    return true;
                }
            } else {
                consecutives = 0;
            }
        }
        return false;
    }
}
