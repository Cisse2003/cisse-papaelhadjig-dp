package jeu;

import jeu.personnage.Personnage;

public class JeuFacade {
    private Equipe equipe;

    public JeuFacade(String nomEquipe) {
        this.equipe = new Equipe(nomEquipe);
    }

    public void ajouterMembre(Personnage personnage) {
        equipe.ajouterMembre(personnage);
    }

    public void supprimerMembre(Personnage personnage) {
        equipe.retirerMembre(personnage);
    }

    public void lancerAttaque() {
        for (ComposantEquipe membre : equipe.getMembres()) {
            if (membre instanceof Personnage) {
                ((Personnage) membre).attaquer();
            }
        }
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }
}
