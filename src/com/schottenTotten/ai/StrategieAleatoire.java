package com.schottenTotten.ai;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class StrategieAleatoire implements StrategieIA{//pour founir la methode definie dans strategieIA 
    @Override // pour realiser la methode choisi par startaegieIA
    public Carte choisirCarte(Joueur joueur){
        if (joueur==null){//si le nom du joueurIA n'est pas encore definie
            throw new IllegalArgumentException("le robot doit avoir un nom");
        }
        List<Carte> cartes=joueur.getMain(); //pour pouvoir avoir  la main sur les cartes 
        if (cartes.isEmpty()){
            throw new IllegalStateException("la liste des cartes est vides");
        }
        int indice= ThreadLocalRandom.current().nextInt(cartes.size());
        return cartes.get(indice);
        
    }
}