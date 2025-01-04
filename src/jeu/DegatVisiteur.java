package jeu;

import jeu.personnage.Guerisseur;
import jeu.personnage.Guerrier;
import jeu.personnage.Roi;
import jeu.personnage.Sorcier;

public class DegatVisiteur implements VisiteurPersonnage{
    private int bonusDegat;

    public DegatVisiteur(int bonusDegat) {
        this.bonusDegat = bonusDegat;
    }

    @Override
    public void visiterGuerrier(Guerrier guerrier) {
        guerrier.getArme().setDegat(bonusDegat);
    }

    @Override
    public void visiterRoi(Roi roi) {
        roi.getArme().setDegat(bonusDegat);
    }

    @Override
    public void visiterSorcier(Sorcier sorcier) {
        sorcier.getArme().setDegat(bonusDegat);
    }

    @Override
    public void visiterGuerisseur(Guerisseur guerisseur) {
        guerisseur.getArme().setDegat(bonusDegat);
    }

    //Getter
    public int getBonusDegat() {
        return bonusDegat;
    }

    //Setter
    public void setBonusDegat(int bonusDegat) {
        this.bonusDegat = bonusDegat;
    }
}
