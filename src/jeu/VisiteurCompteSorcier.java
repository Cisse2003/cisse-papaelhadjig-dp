package jeu;

public class VisiteurCompteSorcier implements VisiteurPersonnage {
    private int compteur = 0;
    @Override
    public void visiterGuerrier(Guerrier guerrier) {
        // Ne rien faire
    }

    @Override
    public void visiterRoi(Roi roi) {
        // Ne rien faire
    }

    @Override
    public void visiterSorcier(Sorcier sorcier) {
        this.compteur++;
    }

    @Override
    public void visiterGuerisseur(Guerisseur guerisseur) {
        // Ne rien faire
    }

    //Getter
    public int getCompteur() {
        return compteur;
    }
}
