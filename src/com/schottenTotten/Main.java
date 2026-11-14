package com.schottenTotten;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Couleur;

public class Main {

    public static void main(String[] args) {

        Carte carte1 = new Carte(7, Couleur.ROUGE);
        Carte carte2 = new Carte(3, Couleur.BLEU);

        System.out.println(carte1);
        System.out.println(carte2);

        System.out.println(
            "Valeur : " + carte1.getValeur()
        );
    }
}