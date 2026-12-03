package com.schottenTotten.controller;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Couleur;

/** Permet à Joueur, Pioche et VueConsole de manipuler aussi les cartes Tactique. */
final class CarteTactique extends Carte {
    enum Type {
        JOKER("Joker"), ESPION("Espion"), PORTE_BOUCLIER("Porte-Bouclier"),
        COLIN_MAILLARD("Colin-Maillard"), COMBAT_DE_BOUE("Combat de Boue"),
        CHASSEUR_DE_TETE("Chasseur de Tête"), STRATEGE("Stratège"),
        BANSHEE("Banshee"), TRAITRE("Traître");

        private final String nom;

        Type(String nom) {
            this.nom = nom;
        }
    }

    private final Type type;

    CarteTactique(Type type) {
        // La valeur et la couleur réelles d'une troupe d'élite sont évaluées à la revendication.
        super(1, Couleur.ROUGE);
        this.type = type;
    }

    Type type() {
        return type;
    }

    @Override
    public String toString() {
        return type.nom;
    }
}
