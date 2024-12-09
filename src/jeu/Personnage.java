package jeu;

public abstract class Personnage extends ComposantEquipe{
    protected int pointsDeVie;
    protected int niveau;
    protected String nom;
    protected Arme arme;

    public Personnage(int pointsDeVie, int niveau, String nom, Arme arme) {
        this.pointsDeVie = pointsDeVie;
        this.niveau = niveau;
        this.nom = nom;
        this.arme = arme;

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

    @Override
    public abstract void accepterVisiteur(VisiteurPersonnage visiteur);
}
