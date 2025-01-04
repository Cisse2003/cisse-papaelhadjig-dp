package jeu.personnage;

import jeu.arme.Arme;
import jeu.VisiteurPersonnage;

public class Sorcier extends Personnage {
    private int intelligence;

    public Sorcier(int pointsDeVie, int niveau, String nom, Arme arme, int intelligence) {
        super(pointsDeVie, niveau, nom, arme);
        this.intelligence = intelligence;
    }

    public int getIntelligence() {
        return intelligence;
    }

    @Override
    public int getForce() {
        return 0;
    }

    @Override
    public void accepterVisiteur(VisiteurPersonnage visiteur) {
        visiteur.visiterSorcier(this);
    }
}
