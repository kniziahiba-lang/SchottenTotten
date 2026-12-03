package com.schottenTotten.controller;

import com.schottenTotten.model.Borne;
import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.ArrayList;
import java.util.List;

/** Données de partie que l'API actuelle de Borne n'expose pas. */
final class BorneJeu extends Borne {
    private final int numero;
    private final List<Carte> cartes1;
    private final List<Carte> cartes2;
    private final List<CarteTactique> modes = new ArrayList<>();
    private final int[] ordreCompletion = new int[2];
    private int dernierOrdre;
    private Joueur gagnant;

    BorneJeu(int numero) {
        this(numero, new ArrayList<>(), new ArrayList<>());
    }

    private BorneJeu(int numero, ArrayList<Carte> cartes1, ArrayList<Carte> cartes2) {
        super(numero, cartes1, cartes2);
        this.numero = numero;
        this.cartes1 = cartes1;
        this.cartes2 = cartes2;
    }

    int numero() {
        return numero;
    }

    List<Carte> cartes(int cote) {
        return cote == 0 ? cartes1 : cartes2;
    }

    List<CarteTactique> modes() {
        return modes;
    }

    int capacite() {
        return modes.stream().anyMatch(c -> c.type() == CarteTactique.Type.COMBAT_DE_BOUE)
                ? 4 : 3;
    }

    boolean colinMaillard() {
        return modes.stream().anyMatch(c -> c.type() == CarteTactique.Type.COLIN_MAILLARD);
    }

    boolean accepteCarte(int cote) {
        return gagnant == null && !complete(cote);
    }

    boolean complete(int cote) {
        return cartes(cote).size() == capacite();
    }

    int ordreCompletion(int cote) {
        return ordreCompletion[cote];
    }

    void poser(int cote, Carte carte) {
        cartes(cote).add(carte);
        if (complete(cote)) {
            ordreCompletion[cote] = ++dernierOrdre;
        }
    }

    Carte retirer(int cote, int index) {
        Carte carte = cartes(cote).remove(index);
        ordreCompletion[cote] = 0;
        return carte;
    }

    void ajouterMode(CarteTactique carte) {
        modes.add(carte);
        if (carte.type() == CarteTactique.Type.COMBAT_DE_BOUE) {
            ordreCompletion[0] = 0;
            ordreCompletion[1] = 0;
        }
    }

    Joueur gagnant() {
        return gagnant;
    }

    void attribuer(Joueur joueur) {
        gagnant = joueur;
        joueur.incrementerBornesGagnees();
    }
}
