
package com.schottenTotten.model;

import java.util.ArrayList;

public class Joueur {
    private String nom;
    private ArrayList<Carte> main;
    private int nombreBornesGagnees;

    public Joueur(String nom) {
        this.nom = nom;
        this.main = new ArrayList<>();
        this.nombreBornesGagnees = 0;
    }

    public String getNom() {
        return nom;
    }

    public ArrayList<Carte> getMain() {
        return main;
    }

    public int getNombreBornesGagnees() {
        return nombreBornesGagnees;
    }

    @Override
    public String toString() {
        return nom + " " + main + " " + nombreBornesGagnees;
    }
}
