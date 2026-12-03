package com.schottenTotten.ai;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class StrategieAleatoire implements StrategieIA {
    @Override
    public Carte choisirCarte(Joueur joueur) {
        Objects.requireNonNull(joueur, "Le joueur est obligatoire.");
        if (joueur.getMain().isEmpty()) {
            throw new IllegalStateException("Le joueur n'a aucune carte en main.");
        }
        return choisirParmi(joueur.getMain());
    }

    @Override
    public <T> T choisirParmi(List<T> options) {
        if (options.isEmpty()) {
            throw new IllegalArgumentException("Il faut au moins une option.");
        }
        return options.get(ThreadLocalRandom.current().nextInt(options.size()));
    }
}
