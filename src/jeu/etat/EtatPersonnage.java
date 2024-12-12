package jeu.etat;

import jeu.Personnage;

public interface EtatPersonnage {
    void executerAttaque(Personnage personnage);
    void seReposer(Personnage personnage);
}
