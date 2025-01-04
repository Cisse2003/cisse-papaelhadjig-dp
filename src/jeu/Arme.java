package jeu;

public abstract class Arme {
    protected int degat;
    protected String nom;
    protected  double poids;

    public Arme(int degat, String nom, double poids) {
        this.degat = degat;
        this.nom = nom;
        this.poids = poids;
    }

    public int getDegat() {
        return degat;
    }
    public void setDegat(int degat) {
        this.degat += degat;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public double getPoids() {
        return poids;
    }
    public void setPoids(double poids) {
        this.poids = poids;
    }
}
