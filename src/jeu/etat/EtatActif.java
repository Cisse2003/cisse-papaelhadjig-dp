package jeu.etat;

import jeu.personnage.Personnage;

public class EtatActif implements EtatPersonnage {
    @Override
    public void executerAttaque(Personnage personnage) {
        System.out.println(personnage.getNom() + " attaque avec force !");
    }

    @Override
    public void seReposer(Personnage personnage) {
        System.out.println(personnage.getNom() + " se repose.");
    }
}
