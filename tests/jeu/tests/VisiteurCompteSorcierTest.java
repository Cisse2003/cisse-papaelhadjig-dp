package jeu.tests;

import jeu.*;
import jeu.arme.Epee;
import jeu.personnage.Guerrier;
import jeu.personnage.Sorcier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VisiteurCompteSorcierTest {

    @Test
    void testCompteSorcierDansEquipe() {
        Equipe equipe = new Equipe("Les Magiciens");
        Sorcier sorcier1 = new Sorcier(80, 3, "Merlin", new Epee(30, "Flamberge", 5.5, 80), 90);
        Sorcier sorcier2 = new Sorcier(70, 2, "Gandalf", new Epee(25, "Glamdring", 4.5, 70), 85);
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        equipe.ajouterMembre(sorcier1);
        equipe.ajouterMembre(sorcier2);
        equipe.ajouterMembre(guerrier);

        VisiteurCompteSorcier visiteurCompteSorcier = new VisiteurCompteSorcier();
        equipe.accepterVisiteur(visiteurCompteSorcier);

        assertEquals(2, visiteurCompteSorcier.getCompteur(), "Erreur : Le visiteur devrait compter 2 sorciers dans l'équipe.");
    }

    @Test
    void testCompteSorcierAvecSousEquipes() {
        Equipe equipePrincipale = new Equipe("Alliance");
        Equipe sousEquipe = new Equipe("Les Apprentis");

        Sorcier sorcier1 = new Sorcier(80, 3, "Merlin", new Epee(30, "Flamberge", 5.5, 80), 90);
        Sorcier sorcier2 = new Sorcier(70, 2, "Gandalf", new Epee(25, "Glamdring", 4.5, 70), 85);
        Sorcier sorcier3 = new Sorcier(60, 1, "Saroumane", new Epee(20, "Anglachel", 3.5, 60), 80);
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);

        equipePrincipale.ajouterMembre(sorcier1);
        equipePrincipale.ajouterMembre(guerrier);
        sousEquipe.ajouterMembre(sorcier2);
        sousEquipe.ajouterMembre(sorcier3);

        equipePrincipale.ajouterMembre(sousEquipe);

        VisiteurCompteSorcier visiteurCompteSorcier = new VisiteurCompteSorcier();
        equipePrincipale.accepterVisiteur(visiteurCompteSorcier);

        assertEquals(3, visiteurCompteSorcier.getCompteur(), "Erreur : Le visiteur devrait compter 3 sorciers dans l'équipe et ses sous-équipes.");
    }

    @Test
    void testAucunSorcier() {
        Equipe equipe = new Equipe("Les Guerriers");
        Guerrier guerrier1 = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        Guerrier guerrier2 = new Guerrier(120, 2, "Achille", new Epee(60, "Brise-Lames", 15.0, 110), 90);

        equipe.ajouterMembre(guerrier1);
        equipe.ajouterMembre(guerrier2);

        VisiteurCompteSorcier visiteurCompteSorcier = new VisiteurCompteSorcier();
        equipe.accepterVisiteur(visiteurCompteSorcier);

        assertEquals(0, visiteurCompteSorcier.getCompteur(), "Erreur : Le visiteur ne devrait trouver aucun sorcier.");
    }
}