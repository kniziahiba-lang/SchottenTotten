
package com.schottenTotten;

import com.schottenTotten.model.*;

import java.util.ArrayList;
import java.util.List;

import com.schottenTotten.controller.RegleDuJeu;

public class TestRegleDuJeu {

    public static void main(String[] args) {

        RegleDuJeu regles = new RegleDuJeu();

        // Test 1 : Suite couleur
        Combinaison c1 = new Combinaison();
        c1.ajouterCarte(new Carte(3, Couleur.ROUGE));
        c1.ajouterCarte(new Carte(4, Couleur.ROUGE));
        c1.ajouterCarte(new Carte(5, Couleur.ROUGE));

        System.out.println("Test 1 : " + regles.determinerType(c1));

        // Test 2 : Brelan
        Combinaison c2 = new Combinaison();
        c2.ajouterCarte(new Carte(5, Couleur.ROUGE));
        c2.ajouterCarte(new Carte(5, Couleur.BLEU));
        c2.ajouterCarte(new Carte(5, Couleur.VERT));

        System.out.println("Test 2 : " + regles.determinerType(c2));

        // Test 3 : Couleur
        Combinaison c3 = new Combinaison();
        c3.ajouterCarte(new Carte(1, Couleur.BLEU));
        c3.ajouterCarte(new Carte(4, Couleur.BLEU));
        c3.ajouterCarte(new Carte(8, Couleur.BLEU));

        System.out.println("Test 3 : " + regles.determinerType(c3));

        // Test 4 : Suite
        Combinaison c4 = new Combinaison();
        c4.ajouterCarte(new Carte(3, Couleur.ROUGE));
        c4.ajouterCarte(new Carte(4, Couleur.BLEU));
        c4.ajouterCarte(new Carte(5, Couleur.VERT));

        System.out.println("Test 4 : " + regles.determinerType(c4));

        // Test 5 : Somme
        Combinaison c5 = new Combinaison();
        c5.ajouterCarte(new Carte(1, Couleur.ROUGE));
        c5.ajouterCarte(new Carte(4, Couleur.BLEU));
        c5.ajouterCarte(new Carte(8, Couleur.VERT));

        System.out.println("Test 5 : " + regles.determinerType(c5));

        // Test 6 : combinaison incomplète
        Combinaison c6 = new Combinaison();
        c6.ajouterCarte(new Carte(3, Couleur.ROUGE));
        c6.ajouterCarte(new Carte(4, Couleur.BLEU));

        try {
            regles.determinerType(c6);
            System.out.println("Erreur : une combinaison incomplète a été acceptée.");
        } catch (IllegalStateException e) {
            System.out.println("Test 6 réussi : combinaison incomplète refusée.");
        }

        // Test 7 : combinaison nulle
        try {
            regles.determinerType(null);
            System.out.println("Erreur : une combinaison nulle a été acceptée.");
        } catch (IllegalArgumentException e) {
            System.out.println("Test 7 réussi : combinaison nulle refusée.");
        }

        // Test 8 : la suite couleur bat le brelan
        System.out.println("Test 8 : " +
            regles.comparerCombinaisons(c1, c2));

        // Test 9 : le brelan avec la plus grande somme gagne
        Combinaison c9 = new Combinaison();
        c9.ajouterCarte(new Carte(7, Couleur.ROUGE));
        c9.ajouterCarte(new Carte(7, Couleur.BLEU));
        c9.ajouterCarte(new Carte(7, Couleur.VERT));

        System.out.println("Test 9 : " +
            regles.comparerCombinaisons(c2, c9));
        // Test 10 : attribution d'une borne
        Joueur alice = new Joueur("Alice");
        Joueur bob = new Joueur("Bob");

        Borne borne = new Borne(1, alice, bob);

        borne.attribuerBorne(alice);

        System.out.println("Test 10 : " + borne.getJoueurGagnant().getNom());
        System.out.println("Bornes gagnées par Alice : "
            + alice.getNombreBornesGagnees());

                // Test 11 : déterminer automatiquement le gagnant d'une borne

        Joueur charlie = new Joueur("Charlie");
        Joueur david = new Joueur("David");

        Borne borne2 = new Borne(2, charlie, david);

        // Charlie pose une suite couleur : 3, 4, 5
        borne2.ajouterCarte(charlie, new Carte(3, Couleur.ROUGE));
        borne2.ajouterCarte(charlie, new Carte(4, Couleur.ROUGE));
        borne2.ajouterCarte(charlie, new Carte(5, Couleur.ROUGE));

        // David pose un brelan : 7, 7, 7
        borne2.ajouterCarte(david, new Carte(7, Couleur.BLEU));
        borne2.ajouterCarte(david, new Carte(7, Couleur.VERT));
        borne2.ajouterCarte(david, new Carte(7, Couleur.JAUNE));

        Joueur gagnant = regles.determinerGagnant(borne2);

        System.out.println("Test 11 : gagnant = " + gagnant.getNom());
        System.out.println("Bornes gagnées par Charlie : "
            + charlie.getNombreBornesGagnees());

        // Test 12 : victoire avec 3 bornes consécutives

        Joueur eve = new Joueur("Eve");
        Joueur frank = new Joueur("Frank");

        List<Borne> bornesTest = new ArrayList<>();

        for (int i = 1; i <= 9; i++) {
            bornesTest.add(new Borne(i, eve, frank));
        }

        // Eve remporte les bornes 1, 2 et 3
        bornesTest.get(0).attribuerBorne(eve);
        bornesTest.get(1).attribuerBorne(eve);
        bornesTest.get(2).attribuerBorne(eve);

        System.out.println("Test 12 : "
            + regles.verifierVictoire(eve, bornesTest));

        // Test 13 : victoire avec 5 bornes non consécutives
        Joueur george = new Joueur("George");
        Joueur helen = new Joueur("Helen");

        List<Borne> bornesTest2 = new ArrayList<>();

        for (int i = 1; i <= 9; i++) {
            bornesTest2.add(new Borne(i, george, helen));
        }

        // George remporte les bornes 1, 3, 5, 7 et 9
        bornesTest2.get(0).attribuerBorne(george);
        bornesTest2.get(2).attribuerBorne(george);
        bornesTest2.get(4).attribuerBorne(george);
        bornesTest2.get(6).attribuerBorne(george);
        bornesTest2.get(8).attribuerBorne(george);

        System.out.println("Test 13 : "
            + regles.verifierVictoire(george, bornesTest2));

        // Test 14 : égalité parfaite, départage par ordre de pose

        Joueur alice2 = new Joueur("Alice");
        Joueur bob2 = new Joueur("Bob");

        Borne borne3 = new Borne(3, alice2, bob2);

        // Alice pose ses trois cartes
        borne3.ajouterCarte(alice2, new Carte(2, Couleur.ROUGE));
        borne3.ajouterCarte(alice2, new Carte(5, Couleur.BLEU));
        borne3.ajouterCarte(alice2, new Carte(8, Couleur.VERT));

        // Bob pose ses trois cartes
        borne3.ajouterCarte(bob2, new Carte(2, Couleur.JAUNE));
        borne3.ajouterCarte(bob2, new Carte(5, Couleur.ORANGE));
        borne3.ajouterCarte(bob2, new Carte(8, Couleur.VIOLET));

        Joueur gagnant2 = regles.determinerGagnant(borne3);

        System.out.println("Test 14 : gagnant = " + gagnant2.getNom());
    }
    
}
