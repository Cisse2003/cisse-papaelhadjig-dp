package jeu.personnage;

import jeu.arme.Arme;
import jeu.ComposantEquipe;
import jeu.VisiteurPersonnage;
import jeu.etat.EtatActif;
import jeu.etat.EtatPersonnage;
import jeu.strategie.StrategieCombat;
import jeu.strategie.StrategieNeutre;

public abstract class Personnage extends ComposantEquipe {
    protected int pointsDeVie;
    protected int niveau;
    protected String nom;
    protected Arme arme;
    protected StrategieCombat strategieCombat;
    protected EtatPersonnage etat;

    public Personnage(int pointsDeVie, int niveau, String nom, Arme arme) {
        this.pointsDeVie = pointsDeVie;
        this.niveau = niveau;
        this.nom = nom;
        this.arme = arme;
        this.strategieCombat = new StrategieNeutre();
        this.etat = new EtatActif();
    }

    //Getters
    public int getPointsDeVie() {
        return pointsDeVie;
    }
    public int getNiveau() {
        return niveau;
    }
    public String getNom() {
        return nom;
    }
    public Arme getArme() {
        return arme;
    }

    //Setters
    public void setPointsDeVie(int pointsDeVie) {
        this.pointsDeVie = pointsDeVie;
    }

    public void setNiveau(int niveau) {
        this.niveau += niveau;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setArme(Arme arme) {
        this.arme = arme;
    }

    public void setComportementCombat(StrategieCombat strategieCombat) {
        this.strategieCombat = strategieCombat;
    }

    public void setEtat(EtatPersonnage etat) {this.etat = etat;}

    public void executerAttaque() {etat.executerAttaque(this);}

    public void seReposer() {etat.seReposer(this);}

    public int attaquer() {
        return strategieCombat.attaquer(getForce());
    }

    public void subirAttaque(int degats) {
        this.pointsDeVie -= strategieCombat.subirDegats(degats);
    }

    public abstract int getForce();
    @Override
    public abstract void accepterVisiteur(VisiteurPersonnage visiteur);
}
