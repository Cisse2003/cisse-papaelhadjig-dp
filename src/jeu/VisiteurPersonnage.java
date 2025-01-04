package jeu;

public interface VisiteurPersonnage {
    void visiterGuerrier(Guerrier guerrier);
    void visiterRoi(Roi roi);
    void visiterSorcier(Sorcier sorcier);
    void visiterGuerisseur(Guerisseur guerisseur);
}
