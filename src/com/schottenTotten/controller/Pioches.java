package com.schottenTotten.controller;

import com.schottenTotten.model.Carte;
import com.schottenTotten.model.Joueur;
import com.schottenTotten.model.Pioche;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumMap;
import java.util.List;

final class Pioches {
    enum Type {
        CLAN, TACTIQUE
    }

    private final EnumMap<Type, Pioche> initiales = new EnumMap<>(Type.class);
    private final EnumMap<Type, Deque<Carte>> fonds = new EnumMap<>(Type.class);

    Pioches(boolean tactique) {
        initiales.put(Type.CLAN, new Pioche());
        if (tactique) {
            ArrayList<Carte> cartes = new ArrayList<>();
            for (CarteTactique.Type type : CarteTactique.Type.values()) {
                cartes.add(new CarteTactique(type));
            }
            cartes.add(new CarteTactique(CarteTactique.Type.JOKER));
            initiales.put(Type.TACTIQUE, new Pioche(cartes));
        }
        for (Type type : initiales.keySet()) {
            initiales.get(type).melangerLesCartes();
            fonds.put(type, new ArrayDeque<>());
        }
    }

    List<Type> disponibles() {
        return initiales.keySet().stream().filter(type -> nombreRestant(type) > 0).toList();
    }

    int totalRestant() {
        return initiales.keySet().stream().mapToInt(this::nombreRestant).sum();
    }

    private int nombreRestant(Type type) {
        return initiales.get(type).getNombreCartesRestantes() + fonds.get(type).size();
    }

    void piocher(Joueur joueur, Type type) {
        Carte carte = initiales.get(type).piocher();
        if (carte == null) {
            carte = fonds.get(type).pollFirst();
        }
        if (carte != null) {
            joueur.recevoirCarte(carte);
        }
    }

    void remettreAuFond(Carte carte) {
        Type type = carte instanceof CarteTactique ? Type.TACTIQUE : Type.CLAN;
        fonds.get(type).addLast(carte);
    }
}
