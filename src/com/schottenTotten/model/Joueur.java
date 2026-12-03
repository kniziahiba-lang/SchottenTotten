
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
    
    public void recevoirCarte( Carte carte){
        main.add(carte);
    }



    // remove : suppr la carte située à l'indice index
    // et ret la carte suppr

    public Carte jouerCarte(int index) {
    if (index < 0 || index >= main.size()) {
        throw new IllegalArgumentException("Indice invalide !");
    }

    return main.remove(index);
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
    public void incrementerBornesGagnees() {
    nombreBornesGagnees++;
}
    @Override
    public String toString() {
        return nom + " " + main + " " + nombreBornesGagnees;
    }
}
