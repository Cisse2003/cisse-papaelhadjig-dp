package jeu.personnage;

import jeu.arme.Arme;
import jeu.VisiteurPersonnage;

public class Guerrier extends Personnage {
    private int force;

    public Guerrier(int pointsDeVie, int niveau, String nom, Arme arme, int force) {
        super(pointsDeVie, niveau, nom, arme);
        this.force = force;
    }

    public int getForce() {
        return force;
    }

    @Override
    public void accepterVisiteur(VisiteurPersonnage visiteur) {
        visiteur.visiterGuerrier(this);
    }
}