package com.schottenTotten.ai;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class JoueurIA extends Joueur{

    private final StrategieIA strategie; //choisir la strategie avec laquelle on va choisir la carte 
    //Créer le nom de l'IA  
    public JoueurIA(String nom, StrategieIA strategie) {
        //Appelle le constructeur de la classe Joueur pour pouvoir lui attribuer un nom et sa main ainsi que la strategi choisie pour choisir la carte
        super(nom);
        this.strategie=strategie;
    }
    public Carte choisirCarte( ){
        List<Carte> cartes=getMain();//pour avoir la main et pouvoir récuperer le nombre de cartes 
    }

    if (cartes.isEmpty){
        throw new IllegalStateException("La combinaison contient déjà trois cartes.");/**Exception si les cartes sont vides */
    }
    //int taille= cartes.size();
    indice_aleatoire=ThreadLocalRandom.current().nextInt(cartes.size());
    return cartes.get(indice_aleatoire);
    
}