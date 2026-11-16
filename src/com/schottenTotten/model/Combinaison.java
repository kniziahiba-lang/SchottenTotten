package com.schottenTotten.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**Représente les cartes posées par un joueur sur une borne, une combinaison peut contenir jusqu'à trois cartes*/
public class Combinaison {
    // Une formation sur une borne comporte au maximum trois cartes.
    private static final int NOMBRE_MAX_CARTES = 3;
    // Liste des cartes de cette combinaison.
    private final List<Carte> cartes;

    //Crée une combinaison vide.
    public Combinaison() {
        cartes = new ArrayList<>();
    }

    // Ajoute une carte à la combinaison
      //@param carte la carte à ajouter
    public void ajouterCarte(Carte carte) {
        // On vérifie que la carte existe.
        if (carte == null) {
            throw new IllegalArgumentException("La carte ne peut pas être nulle.");
        }

        // On empêche d'ajouter plus de trois cartes.
        if (cartes.size() >= NOMBRE_MAX_CARTES) {
            throw new IllegalStateException(
                "La combinaison contient déjà trois cartes."
            );
        }

        cartes.add(carte);
    }

    //Indique si les trois cartes ont été posées.
    public boolean estComplete() {
        return cartes.size() == NOMBRE_MAX_CARTES;
    }

    // Retourne le nombre de cartes posées.
    public int getNombreCartes() {
        return cartes.size();
    }

    // Retourne les cartes sans permettre à une autre classe de modifier directement la liste.
    public List<Carte> getCartes() {
        return Collections.unmodifiableList(new ArrayList<>(cartes));
    }

    // Calcule la somme des valeurs des cartes.
    public int calculerSomme() {
        int somme = 0;

        for (Carte carte : cartes) {
            somme += carte.getValeur();
        }

        return somme;
    }

    //Transforme la combinaison en texte lisible
    @Override
    public String toString() {
        return cartes.toString();
    }
}
