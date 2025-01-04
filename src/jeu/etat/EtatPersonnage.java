package jeu.etat;

import jeu.personnage.Personnage;

public interface EtatPersonnage {
    void executerAttaque(Personnage personnage);
    void seReposer(Personnage personnage);
}
