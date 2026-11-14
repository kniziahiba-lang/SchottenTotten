package com.schottenTotten.model;

public class Carte {
    private final int valeur;
    private final Couleur couleur;
    // final: une fois val et col crée pas de modif

    // constructeur pr l'initialisation 
    public Carte (int valeur, Couleur couleur){
        if (valeur < 1  || valeur > 9){
            throw new IllegalArgumentException(
                "La valeur doit être comprise entre 1 et 9"
            );
        }

        if (couleur == null ){
            throw new IllegalArgumentException(
                "La couleur ne peut pas être nulle");

        }

        this.valeur = valeur;
        this.couleur = couleur;


    }

    // Getters :
    // Un getter permet à une autre classe d'accéder
    //  à une information tout en conservant l'attribut privé


    public int getValeur() {
        return valeur;
    }

    public Couleur getCouleur() {
        return couleur;
    }

    @Override
    public String toString() {
        return couleur + " " + valeur;
    }




    
}
