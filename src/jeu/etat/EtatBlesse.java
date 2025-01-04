package jeu.etat;

import jeu.personnage.Personnage;

public class EtatBlesse implements EtatPersonnage {
    @Override
    public void executerAttaque(Personnage personnage) {
        System.out.println(personnage.getNom() + " attaque faiblement en raison de ses blessures.");
    }

    @Override
    public void seReposer(Personnage personnage) {
        System.out.println(personnage.getNom() + " se repose pour guérir ses blessures.");
    }
}

