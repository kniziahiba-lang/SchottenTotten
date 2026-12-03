package com.schottenTotten.model;

// Objects fournit des outils pour comparer les attributs d'une carte.
import java.util.Objects;

/**
 * Représente une carte de base du jeu.
 * Chaque carte possède une couleur et une valeur.
 */
public class Carte {

    // private : seul le code de cette classe peut accéder directement à ces attributs.
    // final : leur valeur ne pourra pas changer après la création de la carte.
    private final Couleur couleur;
    private final int valeur;

    /**
     * Construit une carte après avoir vérifié ses informations.
     *
     * @param couleur la couleur de la carte
     * @param valeur sa valeur, comprise entre 1 et 9
     */
    public Carte(Couleur couleur, int valeur) {

        // Une carte doit toujours avoir une couleur.
        if (couleur == null) {
            throw new IllegalArgumentException(
                "La couleur ne peut pas être nulle."
            );
        }

        // Les cartes de base ont des valeurs de 1 à 9.
        if (valeur < 1 || valeur > 9) {
            throw new IllegalArgumentException(
                "La valeur doit être comprise entre 1 et 9."
            );
        }

        // this.couleur désigne l'attribut de la carte créée.
        // couleur désigne la valeur reçue en paramètre.
        this.couleur = couleur;
        this.valeur = valeur;
    }

    /**
     * Donne accès à la couleur sans permettre de la modifier.
     */
    public Couleur getCouleur() {
        return couleur;
    }

    /**
     * Donne accès à la valeur sans permettre de la modifier.
     */
    public int getValeur() {
        return valeur;
    }

    /**
     * Fournit une version lisible de la carte,
     * par exemple : ROUGE 5.
     */
    @Override
    public String toString() {
        return couleur + " " + valeur;
    }

    /**
     * Indique si deux cartes ont la même couleur et la même valeur.
     * Cette méthode est utile pour comparer des cartes.
     */
    @Override
    public boolean equals(Object objet) {

        // Une carte est toujours égale à elle-même.
        if (this == objet) {
            return true;
        }

        // Si l'objet comparé n'est pas une carte, il ne peut pas être égal.
        if (!(objet instanceof Carte)) {
            return false;
        }

        // On transforme l'objet en Carte pour comparer ses attributs.
        Carte autre = (Carte) objet;

        return valeur == autre.valeur && couleur == autre.couleur;
    }

    /**
     * Produit un nombre cohérent avec equals.
     * Java l'utilise notamment pour ranger des cartes dans certaines collections.
     */
    @Override
    public int hashCode() {
        return Objects.hash(couleur, valeur);
    }
}


package com.schottenTotten.model
import java.util.Objects;

public class Carte{
    private final int valeur 
    private final Couleur couleur;

    @param couleur;
    @param valeur;

public Carte (Couleur couleur, int valeur){

    if (couleur== null){
        throw new IllegalArgumentException("il ny aucune couleur selectionnée");
    }

    if(valeur <1 || valeur>9){
        throw now IllegalArgumentExeption("la valeu doit etre entre 1 et 9")
    }
    
    THIS.COULEUR=COULEUR;
    this.valeur=valeur;

    public Couleur getcouleur(){
        return couleur;
    }

    public int getValeur(){
        return valeur;
    }

    @Overrride
    publid string toString(){
        return couleur +" "+valeur;
    }
}
}

