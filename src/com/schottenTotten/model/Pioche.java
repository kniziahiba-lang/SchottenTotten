package com.schottenTotten.model;

import java.util.ArrayList;
import java.util.Collections;


public class Pioche {
    private ArrayList<Carte> cartes;


    public Pioche(){
        this.cartes = new ArrayList<>();
        creationdesCartes();
    }

    public Pioche(ArrayList<Carte> cartes){
        this.cartes = new ArrayList<>(cartes);

    }

    private void creationdesCartes(){
        for (Couleur couleur : Couleur.values()) {
            for (int i=1; i<=9; i++){
                Carte nouvelleCarte = new Carte(i, couleur);
                cartes.add(nouvelleCarte);

            }}
    }

    public void melangerLesCartes(){
            Collections.shuffle(cartes);
        }
            

    public Carte piocher() {
        if (cartes.isEmpty()){
            return null;
        }
        return cartes.remove(0);                
}


public int getNombreCartesRestantes() {
    return cartes.size();
}


}