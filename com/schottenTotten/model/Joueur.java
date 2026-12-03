package com.schottenTotten.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Représente un joueur et les cartes qu'il a en main.
 */
public class Joueur {

    // Nom affiché pour identifier le joueur.
    private final String nom;

    // Cartes que le joueur peut jouer.
    private final List<Carte> main;

    /**
     * Crée un joueur avec un nom et une main vide.
     *
     * @param nom nom du joueur
     */
    public Joueur(String nom) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException(
                "Le nom du joueur ne peut pas être vide."
            );
        }

        this.nom = nom;
        this.main = new ArrayList<>();
    }

    /**
     * Retourne le nom du joueur.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne les cartes en main sans permettre de modifier
     * directement la liste depuis une autre classe.
     */
    public List<Carte> getMain() {
        return Collections.unmodifiableList(new ArrayList<>(main));
    }

    /**
     * Ajoute une carte à la main du joueur.
     *
     * @param carte carte reçue
     */
    public void ajouterCarte(Carte carte) {
        if (carte == null) {
            throw new IllegalArgumentException("La carte ne peut pas être nulle.");
        }

        main.add(carte);
    }

    /**
     * Retire une carte de la main, par exemple quand le joueur la joue.
     *
     * @param carte carte à retirer
     * @return true si la carte était bien dans la main et a été retirée
     */
    public boolean retirerCarte(Carte carte) {
        return main.remove(carte);
    }

    /**
     * Retourne une description lisible du joueur et de sa main.
     */
    @Override
    public String toString() {
        return nom + " : " + main;
    }
}