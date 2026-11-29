package com.schottenTotten.model;

import java.util.ArrayList;

public class Borne {
    private int numero;
    private ArrayList<Carte> cartesJoueur1;
    private ArrayList<Carte> cartesJoueur2;
    Joueur proprietaire; 

    public Borne(int numero, ArrayList<Carte> cartesJoueur1, ArrayList<Carte> cartesJoueur2 ){
        this.numero = numero;
        this.cartesJoueur1 = cartesJoueur1; 
        this.cartesJoueur2 = cartesJoueur2;
        this.proprietaire = null; 

    }

    public void creationBorne(int numero){



    }

    






}