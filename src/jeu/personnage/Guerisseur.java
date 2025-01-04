package jeu.personnage;

import jeu.arme.Arme;
import jeu.VisiteurPersonnage;

public class Guerisseur extends Personnage {
    private int sagesse;

    public Guerisseur(int pointsDeVie, int niveau, String nom, Arme arme, int sagesse) {
        super(pointsDeVie, niveau, nom, arme);
        this.sagesse = sagesse;
    }

    public int getSagesse() {
        return sagesse;
    }

    @Override
    public int getForce() {
        return 0;
    }

    @Override
    public void accepterVisiteur(VisiteurPersonnage visiteur) {
        visiteur.visiterGuerisseur(this);
    }
}

