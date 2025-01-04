package jeu;

import jeu.personnage.Guerisseur;
import jeu.personnage.Guerrier;
import jeu.personnage.Roi;
import jeu.personnage.Sorcier;

public interface VisiteurPersonnage {
    void visiterGuerrier(Guerrier guerrier);
    void visiterRoi(Roi roi);
    void visiterSorcier(Sorcier sorcier);
    void visiterGuerisseur(Guerisseur guerisseur);
}
