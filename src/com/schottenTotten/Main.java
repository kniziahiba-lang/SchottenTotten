package com.schottenTotten;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Couleur;
import com.schottenTotten.model.Joueur;

public class Main {

    public static void main(String[] args) {

        Joueur joueur1 = new Joueur("Alice");

        System.out.println(joueur1);

        System.out.println("Nom : " + joueur1.getNom());
        System.out.println("Main : " + joueur1.getMain());
        System.out.println("Bornes gagnées : "
                + joueur1.getNombreBornesGagnees());
    }
}