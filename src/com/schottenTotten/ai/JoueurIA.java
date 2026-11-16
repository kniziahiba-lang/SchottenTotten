package com.schottenTotten.ia;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

//Représente un joueur contrôlé par l'ordinateur pour le moment, son choix consiste à prendre une carte au hasard dans sa main.
public class JoueurIA extends Joueur {

    //Crée une IA avec un nom.
     //@param nom nom affiché pour l'IA
    public JoueurIA(String nom) {
        super(nom); // Appelle le constructeur de Joueur pour créer son nom et sa main.
    }

    //Choisit au hasard une carte parmi celles de sa main.
     // @return la carte choisie
    //@throws IllegalStateException si sa main est vide
    public Carte choisirCarte() {
        // On récupère la main pour pouvoir compter les cartes et en sélectionner une.
        List<Carte> cartes = getMain();
        // L'IA ne peut rien choisir si elle n'a aucune carte.
        if (cartes.isEmpty()) {
            throw new IllegalStateException("L'IA ne peut pas choisir une carte : sa main est vide." );
        }
        // Génère un indice aléatoire entre 0 inclus et le nombre de cartes exclu.
        int indiceAleatoire = ThreadLocalRandom.current().nextInt(cartes.size());

        // Retourne la carte située à cet indice.
        return cartes.get(indiceAleatoire);
    }
}
