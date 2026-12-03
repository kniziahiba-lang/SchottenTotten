
package com.schottenTotten.controller;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Combinaison;
import com.schottenTotten.model.Borne;
import com.schottenTotten.model.Joueur;

import java.util.List;


public class RegleDuJeu {

    // Les différents types de combinaisons possibles
    public enum TypeCombinaison {
        SUITE_COULEUR(5),
        BRELAN(4),
        COULEUR(3),
        SUITE(2),
        SOMME(1);

        private final int force;

        TypeCombinaison(int force) {
            this.force = force;
        }

        public int getForce() {
            return force;
        }
    }

    // Identifie le type d'une combinaison de trois cartes
    public TypeCombinaison determinerType(Combinaison combinaison) {

        if (combinaison == null) {
            throw new IllegalArgumentException(
                "La combinaison ne peut pas être nulle."
            );
        }

        if (!combinaison.estComplete()) {
            throw new IllegalStateException(
                "La combinaison doit contenir trois cartes."
            );
        }

        List<Carte> cartes = combinaison.getCartes();

        // Vérifier si les trois cartes ont la même couleur
        boolean memeCouleur =
            cartes.get(0).getCouleur().equals(cartes.get(1).getCouleur())
            && cartes.get(1).getCouleur().equals(cartes.get(2).getCouleur());

        // Vérifier si les trois cartes ont la même valeur
        boolean memeValeur =
            cartes.get(0).getValeur() == cartes.get(1).getValeur()
            && cartes.get(1).getValeur() == cartes.get(2).getValeur();

        // Récupérer les valeurs et les trier
        int[] valeurs = {
            cartes.get(0).getValeur(),
            cartes.get(1).getValeur(),
            cartes.get(2).getValeur()
        };

        java.util.Arrays.sort(valeurs);

        // Vérifier si les valeurs sont consécutives
        boolean suite =
            valeurs[1] == valeurs[0] + 1
            && valeurs[2] == valeurs[1] + 1;

        // Identifier la combinaison selon son ordre de puissance
        if (memeCouleur && suite) {
            return TypeCombinaison.SUITE_COULEUR;
        }

        if (memeValeur) {
            return TypeCombinaison.BRELAN;
        }

        if (memeCouleur) {
            return TypeCombinaison.COULEUR;
        }

        if (suite) {
            return TypeCombinaison.SUITE;
        }

        return TypeCombinaison.SOMME;
    }

    // Compare deux combinaisons
    // Retourne :
    // 1 si la première est plus forte
    // -1 si la deuxième est plus forte
    // 0 si elles sont équivalentes

    public int comparerCombinaisons(
        Combinaison combinaison1,
        Combinaison combinaison2
    ) {

        TypeCombinaison type1 = determinerType(combinaison1);
        TypeCombinaison type2 = determinerType(combinaison2);

        // Comparer les catégories de combinaisons
        int comparaisonForce = Integer.compare(
            type1.getForce(),
            type2.getForce()
        );

        if (comparaisonForce != 0) {
            return comparaisonForce;
        }

        // Si les catégories sont identiques, comparer les sommes
        return Integer.compare(
            combinaison1.calculerSomme(),
            combinaison2.calculerSomme()
        );
    }

    public Joueur determinerGagnant(Borne borne) {

        if (borne == null) {
            throw new IllegalArgumentException(
                "La borne ne peut pas être nulle."
            );
        }

        if (borne.estRemportee()) {
            return borne.getJoueurGagnant();
        }

        if (!borne.estComplete()) {
            throw new IllegalStateException(
                "Les deux combinaisons doivent être complètes."
            );
        }

        int resultat = comparerCombinaisons(
            borne.getCombinaisonJoueur1(),
            borne.getCombinaisonJoueur2()
        );

        Joueur gagnant;

        if (resultat > 0) {
            gagnant = borne.getJoueur1();

        } else if (resultat < 0) {
            gagnant = borne.getJoueur2();

        } else {
            // Égalité : départage selon l'ordre de complétion
            if (borne.getOrdreCompletionJoueur1()
                    < borne.getOrdreCompletionJoueur2()) {
                gagnant = borne.getJoueur1();
            } else {
                gagnant = borne.getJoueur2();
            }
        }

        borne.attribuerBorne(gagnant);
        return gagnant;
    }



    public boolean verifierVictoire(Joueur joueur, List<Borne> bornes) {

        if (joueur == null || bornes == null) {
            throw new IllegalArgumentException(
                "Le joueur et la liste des bornes ne peuvent pas être nuls."
            );
        }

        int nombreBornes = 0;
        int consecutives = 0;

        for (Borne borne : bornes) {

            if (borne.getJoueurGagnant() == joueur) {
                nombreBornes++;
                consecutives++;

                if (consecutives == 3) {
                    return true;
                }

            } else {
                consecutives = 0;
            }
        }

        return nombreBornes >= 5;
    }


}
