package com.schottenTotten.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Combinaison {

    public enum Type {
        SOMME(1, "Somme"),
        SUITE(2, "Suite"),
        COULEUR(3, "Couleur"),
        BRELAN(4, "Brelan"),
        SUITE_COULEUR(5, "Suite couleur");

        private final int force;
        private final String libelle;

        Type(int force, String libelle) {
            this.force = force;
            this.libelle = libelle;
        }

        public int getForce() {
            return force;
        }

        @Override
        public String toString() {
            return libelle;
        }
    }

    private final List<Carte> cartes;
    private final Type type;
    private final int somme;

    public Combinaison(List<Carte> cartes) {
        if (cartes == null || cartes.size() != 3) {
            throw new IllegalArgumentException(
                "Une combinaison doit contenir exactement trois cartes."
            );
        }

        // Copie pour ne pas modifier la liste reçue.
        ArrayList<Carte> copie = new ArrayList<>();

        for (Carte carte : cartes) {
            if (carte == null) {
                throw new IllegalArgumentException(
                    "Une carte ne peut pas être nulle."
                );
            }

            // Deux cartes classiques identiques ne peuvent pas exister
            // dans la même combinaison.
            for (Carte precedente : copie) {
                if (carte.getValeur() == precedente.getValeur()
                        && Objects.equals(
                            carte.getCouleur(),
                            precedente.getCouleur()
                        )) {
                    throw new IllegalArgumentException(
                        "La combinaison contient deux cartes identiques."
                    );
                }
            }

            copie.add(carte);
        }

        copie.sort(Comparator.comparingInt(Carte::getValeur));
        this.cartes = Collections.unmodifiableList(copie);

        this.somme = copie.get(0).getValeur()
                   + copie.get(1).getValeur()
                   + copie.get(2).getValeur();

        this.type = determinerType();
    }

    private Type determinerType() {
        int premiere = cartes.get(0).getValeur();
        int deuxieme = cartes.get(1).getValeur();
        int troisieme = cartes.get(2).getValeur();

        boolean suite = deuxieme == premiere + 1
                     && troisieme == deuxieme + 1;

        boolean memeValeur = premiere == deuxieme
                         && deuxieme == troisieme;

        boolean memeCouleur =
            Objects.equals(
                cartes.get(0).getCouleur(),
                cartes.get(1).getCouleur()
            )
            && Objects.equals(
                cartes.get(1).getCouleur(),
                cartes.get(2).getCouleur()
            );

        // Tester d'abord les catégories les plus fortes.
        if (suite && memeCouleur) {
            return Type.SUITE_COULEUR;
        }

        if (memeValeur) {
            return Type.BRELAN;
        }

        if (memeCouleur) {
            return Type.COULEUR;
        }

        if (suite) {
            return Type.SUITE;
        }

        return Type.SOMME;
    }

    /**
     * Résultat positif : cette combinaison est plus forte.
     * Résultat négatif : l'autre combinaison est plus forte.
     * Zéro : même catégorie et même somme.
     */
    public int comparer(Combinaison autre) {
        if (autre == null) {
            throw new IllegalArgumentException(
                "La combinaison à comparer ne peut pas être nulle."
            );
        }

        int comparaisonType = Integer.compare(
            this.type.getForce(),
            autre.type.getForce()
        );

        if (comparaisonType != 0) {
            return comparaisonType;
        }

        return Integer.compare(this.somme, autre.somme);
    }

    public Type getType() {
        return type;
    }

    public int getSomme() {
        return somme;
    }

    public List<Carte> getCartes() {
        return cartes;
    }

    @Override
    public String toString() {
        return type + " : " + cartes + " ; somme = " + somme;
    }
}