package com.schottenTotten.view;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Combinaison;
import com.schottenTotten.model.Joueur;

import java.util.List;
import java.util.Scanner;

public class VueConsole {

    private final Scanner scanner;

    public VueConsole() {
        this.scanner = new Scanner(System.in);
    }

    public void afficherMessage(String message) {
        System.out.println(message);
    }

    public void afficherErreur(String message) {
        System.out.println("Erreur : " + message);
    }

    public void afficherTour(Joueur joueur) {
        System.out.println();
        System.out.println("Tour de " + joueur.getNom());
    }

    public void afficherMain(Joueur joueur) {
        System.out.println("Main de " + joueur.getNom() + " :");

        List<Carte> cartes = joueur.getMain();

        if (cartes.isEmpty()) {
            System.out.println("Aucune carte.");
            return;
        }

        for (int i = 0; i < cartes.size(); i++) {
            System.out.println(
                (i + 1) + " - " + cartes.get(i)
            );
        }
    }

    public String demanderNomJoueur(int numero) {
        while (true) {
            System.out.print("Nom du joueur " + numero + " : ");
            String nom = lireLigne().trim();

            if (!nom.isEmpty()) {
                return nom;
            }

            afficherErreur("Le nom ne peut pas être vide.");
        }
    }

    public int demanderEntier(String message, int minimum, int maximum) {
        if (minimum > maximum) {
            throw new IllegalArgumentException(
                "L'intervalle de saisie est invalide."
            );
        }

        while (true) {
            System.out.print(message);
            String saisie = lireLigne().trim();

            try {
                int choix = Integer.parseInt(saisie);

                if (choix >= minimum && choix <= maximum) {
                    return choix;
                }

                afficherErreur(
                    "Choisis un entier entre "
                    + minimum + " et " + maximum + "."
                );
            } catch (NumberFormatException e) {
                afficherErreur("Tu dois saisir un entier.");
            }
        }
    }

    public int demanderCarte(Joueur joueur) {
        if (joueur.getMain().isEmpty()) {
            throw new IllegalStateException(
                "Ce joueur n'a aucune carte à jouer."
            );
        }

        afficherMain(joueur);

        int choix = demanderEntier(
            "Numéro de la carte à jouer : ",
            1,
            joueur.getMain().size()
        );

        // L'utilisateur choisit de 1 à N,
        // mais les indices Java vont de 0 à N - 1.
        return choix - 1;
    }

    public int demanderBorne(int nombreBornes) {
        if (nombreBornes <= 0) {
            throw new IllegalArgumentException(
                "Il faut au moins une borne."
            );
        }

        int choix = demanderEntier(
            "Numéro de la borne : ",
            1,
            nombreBornes
        );

        return choix - 1;
    }

    /**
     * Chaque liste contient les cartes d'un joueur pour une borne.
     * Les deux listes extérieures suivent le même ordre de bornes.
     *
     * Exemple :
     * cartesJoueur1.get(0) = cartes du joueur 1 sur la première borne.
     */
    public void afficherPlateau(
            Joueur joueur1,
            Joueur joueur2,
            List<? extends List<Carte>> cartesJoueur1,
            List<? extends List<Carte>> cartesJoueur2,
            List<String> proprietaires) {

        if (cartesJoueur1 == null
                || cartesJoueur2 == null
                || proprietaires == null
                || cartesJoueur1.size() != cartesJoueur2.size()
                || cartesJoueur1.size() != proprietaires.size()) {
            throw new IllegalArgumentException(
                "Les données du plateau sont incompatibles."
            );
        }

        System.out.println();
        System.out.println("========== PLATEAU ==========");

        for (int i = 0; i < cartesJoueur1.size(); i++) {
            String proprietaire = proprietaires.get(i);

            System.out.println();
            System.out.println("Borne " + (i + 1));
            System.out.println(
                "Propriétaire : "
                + (proprietaire == null ? "Aucun" : proprietaire)
            );
            System.out.println(
                joueur1.getNom() + " : " + cartesJoueur1.get(i)
            );
            System.out.println(
                joueur2.getNom() + " : " + cartesJoueur2.get(i)
            );
        }

        System.out.println("=============================");
    }

    public void afficherCombinaison(Combinaison combinaison) {
        System.out.println(combinaison);
    }

    public void afficherGagnant(Joueur joueur) {
        System.out.println();
        System.out.println(
            "Victoire de " + joueur.getNom() + " !"
        );
    }

    private String lireLigne() {
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException(
                "L'entrée console a été fermée."
            );
        }

        return scanner.nextLine();
    }
}