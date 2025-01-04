package jeu;

import jeu.personnage.Personnage;

public class AjouterMembreCommande implements Commande {
    private Equipe equipe;
    private Personnage personnage;

    public AjouterMembreCommande(Equipe equipe, Personnage personnage) {
        this.equipe = equipe;
        this.personnage = personnage;
    }

    @Override
    public void excuter() {
        this.equipe.ajouterMembre(this.personnage);
    }

    @Override
    public void annuler() {
        this.equipe.retirerMembre(this.personnage);
    }
}
