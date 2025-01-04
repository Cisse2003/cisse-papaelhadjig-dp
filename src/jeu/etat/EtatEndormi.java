package jeu.etat;

import jeu.personnage.Personnage;

public class EtatEndormi implements EtatPersonnage {
    @Override
    public void executerAttaque(Personnage personnage) {
        System.out.println(personnage.getNom() + " est endormi et ne peut pas executerAttaque.");
    }

    @Override
    public void seReposer(Personnage personnage) {
        System.out.println(personnage.getNom() + " dort profondément.");
    }
}
