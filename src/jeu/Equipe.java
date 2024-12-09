package jeu;

import java.util.ArrayList;
import java.util.List;

public class Equipe extends ComposantEquipe{
    private String nom;
    private List<ComposantEquipe> membres;

    public Equipe(String nom) {
        this.nom = nom;
        this.membres = new ArrayList<>();
    }

    public void ajouterMembre(ComposantEquipe membre) {
        this.membres.add(membre);
    }

    public void retirerMembre(ComposantEquipe membre) {
        this.membres.remove(membre);
    }

    //Getter
    public String getNom() {
        return nom;
    }

    public List<ComposantEquipe> getMembres() {
        return membres;
    }

    @Override
    public void accepterVisiteur(VisiteurPersonnage visiteur) {
        for(ComposantEquipe membre : membres) {
            membre.accepterVisiteur(visiteur);
        }
    }
}
