package jeu;

import jeu.personnage.Guerisseur;
import jeu.personnage.Guerrier;
import jeu.personnage.Roi;
import jeu.personnage.Sorcier;

public class NiveauVisiteur implements VisiteurPersonnage{
    private int niveau;

    public NiveauVisiteur(int niveau) {
        this.niveau = niveau;
    }

    @Override
    public void visiterGuerrier(Guerrier guerrier) {
        guerrier.setNiveau(this.niveau);
    }

    @Override
    public void visiterRoi(Roi roi) {
        roi.setNiveau(this.niveau);
    }

    @Override
    public void visiterSorcier(Sorcier sorcier) {
        sorcier.setNiveau(this.niveau);
    }

    @Override
    public void visiterGuerisseur(Guerisseur guerisseur) {
        guerisseur.setNiveau(this.niveau);
    }

    //Getter

    public int getNiveau() {
        return niveau;
    }

    //Setter
    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }
}
