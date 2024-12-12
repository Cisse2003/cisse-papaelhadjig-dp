package jeu.tests;

import jeu.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandeTest {
    @Test
    void testAnnulerCommande() {
        Equipe equipe = new Equipe("Les Héros");
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        AjouterMembreCommande commande = new AjouterMembreCommande(equipe, guerrier);
        GestionnaireCommandes gestionnaire = new GestionnaireCommandes();

        gestionnaire.executerCommande(commande);
        gestionnaire.annulerDerniereCommande();
    }
}