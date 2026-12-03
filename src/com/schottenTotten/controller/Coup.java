package com.schottenTotten.controller;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.ArrayList;
import java.util.List;

/** Un coup décrit complètement les choix à valider avant de retirer la carte de la main. */
record Coup(int indexMain, BorneJeu origine, int indexSource, BorneJeu cible, String description) {
    private static final Coup PASSER = new Coup(-1, null, -1, null, "Passer");

    static List<Coup> lister(Joueur joueur, int cote, List<BorneJeu> bornes,
            boolean tactiqueAutorisee, boolean jokerDejaJoue, int cartesEnPioche) {
        List<Coup> coups = new ArrayList<>();
        boolean clanPossible = false;
        for (int i = 0; i < joueur.getMain().size(); i++) {
            Carte carte = joueur.getMain().get(i);
            if (!(carte instanceof CarteTactique tactique)) {
                clanPossible |= ajouterPoses(coups, i, carte, cote, bornes);
                continue;
            }
            if (!tactiqueAutorisee) {
                continue;
            }
            switch (tactique.type()) {
                case JOKER -> {
                    if (!jokerDejaJoue) {
                        ajouterPoses(coups, i, carte, cote, bornes);
                    }
                }
                case ESPION, PORTE_BOUCLIER -> ajouterPoses(coups, i, carte, cote, bornes);
                case COLIN_MAILLARD, COMBAT_DE_BOUE -> {
                    for (BorneJeu borne : bornes) {
                        if (borne.gagnant() == null) {
                            coups.add(new Coup(i, null, -1, borne, carte + " sur la borne " + borne.numero()));
                        }
                    }
                }
                case CHASSEUR_DE_TETE -> {
                    if (cartesEnPioche >= 3) {
                        coups.add(new Coup(i, null, -1, null, carte.toString()));
                    }
                }
                case STRATEGE, BANSHEE, TRAITRE ->
                        ajouterRuses(coups, i, tactique, cote, bornes);
            }
        }
        if (!clanPossible) {
            coups.add(PASSER);
        }
        return coups;
    }

    private static boolean ajouterPoses(List<Coup> coups, int indexMain, Carte carte,
            int cote, List<BorneJeu> bornes) {
        boolean possible = false;
        for (BorneJeu borne : bornes) {
            if (borne.accepteCarte(cote)) {
                coups.add(new Coup(indexMain, null, -1, borne,
                        carte + " sur la borne " + borne.numero()));
                possible = true;
            }
        }
        return possible;
    }

    private static void ajouterRuses(List<Coup> coups, int indexMain, CarteTactique tactique,
            int cote, List<BorneJeu> bornes) {
        int coteSource = tactique.type() == CarteTactique.Type.STRATEGE ? cote : 1 - cote;
        for (BorneJeu origine : bornes) {
            if (origine.gagnant() != null) {
                continue;
            }
            List<Carte> cartes = origine.cartes(coteSource);
            for (int i = 0; i < cartes.size(); i++) {
                Carte carte = cartes.get(i);
                String choix = tactique + " : " + carte + " de la borne " + origine.numero();
                if (tactique.type() != CarteTactique.Type.TRAITRE) {
                    coups.add(new Coup(indexMain, origine, i, null, choix + " vers la défausse"));
                }
                if (tactique.type() == CarteTactique.Type.BANSHEE
                        || (tactique.type() == CarteTactique.Type.TRAITRE && carte instanceof CarteTactique)) {
                    continue;
                }
                for (BorneJeu cible : bornes) {
                    if (cible.accepteCarte(cote) && (origine != cible || coteSource != cote)) {
                        coups.add(new Coup(indexMain, origine, i, cible,
                                choix + " vers la borne " + cible.numero()));
                    }
                }
            }
        }
    }

    boolean estPasse() {
        return indexMain < 0;
    }
}
