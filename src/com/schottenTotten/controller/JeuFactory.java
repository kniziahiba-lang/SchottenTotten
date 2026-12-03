package com.schottenTotten.controller;

import com.schottenTotten.model.Joueur;
import com.schottenTotten.view.VueConsole;

public final class JeuFactory {
    public enum Variante {
        CLASSIQUE, TACTIQUE, EXPERT
    }

    private JeuFactory() {
    }

    public static Jeu creer(Variante variante, Joueur joueur1, Joueur joueur2, VueConsole vue) {
        return new Jeu(variante, joueur1, joueur2, vue);
    }
}
