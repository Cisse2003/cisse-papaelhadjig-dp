package jeu.personnage;

import jeu.arme.Arme;
import jeu.VisiteurPersonnage;

public class Roi extends Personnage {
    private int force;
    private String royaume;

    public Roi(int pointsDeVie, int niveau, String nom, Arme arme, int force, String royaume) {
        super(pointsDeVie, niveau, nom, arme);
        this.force = force;
        this.royaume = royaume;
    }

    //Getters
    public int getForce() {
        return force;
    }

    public String getRoyaume() {
        return royaume;
    }

    // Setters
    public void setForce(int force) {
        this.force = force;
    }

    public void setRoyaume(String royaume) {
        this.royaume = royaume;
    }

    @Override
    public void accepterVisiteur(VisiteurPersonnage visiteur) {
        visiteur.visiterRoi(this);
    }
}