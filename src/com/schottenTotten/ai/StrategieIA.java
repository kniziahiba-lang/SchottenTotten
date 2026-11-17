package com.schottenTotten.ai;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

public interface StrategieIA {//interface pour definir une approche de choix de la carte sans donner la methose (les methode seront dans strategiealeatoire)
    Carte choisirCarte(Joueur joueur);

}

