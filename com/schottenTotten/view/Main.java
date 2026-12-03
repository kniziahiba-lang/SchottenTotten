package com.schottenTotten.view;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Combinaison;
import com.schottenTotten.model.Couleur;

/**
 * Point de départ du programme.
 * La méthode main est exécutée quand on lance l'application.
 */
public class Main {

    public static void main(String[] args) {
        // On crée une combinaison vide.
        Combinaison combinaison = new Combinaison();

        // On y ajoute deux cartes.
        combinaison.ajouterCarte(new Carte(Couleur.ROUGE, 3));
        combinaison.ajouterCarte(new Carte(Couleur.BLEU, 5));

        // On affiche la combinaison et quelques informations.
        System.out.println("Combinaison : " + combinaison);
        System.out.println("Nombre de cartes : " + combinaison.getNombreCartes());
        System.out.println("Somme des valeurs : " + combinaison.calculerSomme());
        System.out.println("Est complète ? " + combinaison.estComplete());
    }
}