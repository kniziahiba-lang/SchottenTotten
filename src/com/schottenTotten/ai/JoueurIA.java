package com.schottenTotten.ai;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;

import java.util.List;
import java.util.Objects;

public class JoueurIA extends Joueur {
    private final StrategieIA strategie;

    public JoueurIA(String nom, StrategieIA strategie) {
        super(nom);
        this.strategie = Objects.requireNonNull(strategie, "La stratégie est obligatoire.");
    }

    public Carte choisirCarte() {
        return strategie.choisirCarte(this);
    }

    public <T> T choisirParmi(List<T> options) {
        return strategie.choisirParmi(List.copyOf(options));
    }
}
