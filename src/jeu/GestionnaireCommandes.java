package jeu;

import java.util.Stack;

public class GestionnaireCommandes {
    private Stack<Commande> historique = new Stack<>();

    public void executerCommande(Commande commande) {
        commande.excuter();
        historique.push(commande);
    }

    public void annulerDerniereCommande() {
        if(!historique.isEmpty()) {
            historique.pop().annuler();
        }
    }

    public Stack<Commande> getHistorique() {
        return historique;
    }
}
