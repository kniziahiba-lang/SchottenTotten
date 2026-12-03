package com.schottenTotten.ai;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.List;

public interface StrategieIA {
    Carte choisirCarte(Joueur joueur);

    /** Les options sont déjà validées par le contrôleur. */
    default <T> T choisirParmi(List<T> options) {
        if (options.isEmpty()) {
            throw new IllegalArgumentException("Il faut au moins une option.");
        }
        return options.get(0);
    }
}
