package jeu.tests;

import jeu.*;
import jeu.arme.Epee;
import jeu.personnage.Guerrier;
import jeu.personnage.Roi;
import jeu.personnage.Sorcier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


class JeuFacadeTest {
    @Test
    void testJeuFacade() {
        JeuFacade jeu = new JeuFacade("Les Héros");

        // Ajout de membres à l'équipe
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        Sorcier sorcier = new Sorcier(80, 3, "Merlin", new Epee(30, "Flamberge", 5.5, 80), 90);
        Roi roi = new Roi(120, 2, "Arthur", new Epee(60, "Excalibur", 15.0, 120), 70, "Camelot");

        // Ajout des membres via la facade
        jeu.ajouterMembre(guerrier);
        jeu.ajouterMembre(sorcier);
        jeu.ajouterMembre(roi);

        assertEquals(3, jeu.getEquipe().getMembres().size(),
                "Erreur : L'équipe devrait contenir 3 membres après les ajouts.");

        // Lancer une attaque avec tous les membres
        System.out.println("Lancement d'une attaque collective :");
        jeu.lancerAttaque();

        jeu.supprimerMembre(sorcier);

        assertEquals(2, jeu.getEquipe().getMembres().size(),
                "Erreur : L'équipe devrait contenir 2 membres après la suppression.");

        // Nouvelle attaque après suppression
        System.out.println("Nouvelle attaque après suppression de Merlin :");
        jeu.lancerAttaque();
    }
}