package jeu.tests;

import jeu.*;
import jeu.arme.Epee;
import jeu.personnage.Guerisseur;
import jeu.personnage.Guerrier;
import jeu.personnage.Roi;
import jeu.personnage.Sorcier;

import static org.junit.jupiter.api.Assertions.*;

class DegatVisiteurTest {

    @org.junit.jupiter.api.Test
    void visiterGuerrier() {
        Epee epee = new Epee(50, "Durandal", 12.5, 100);
        Guerrier guerrier = new Guerrier(100, 1, "Conan", epee, 80);
        DegatVisiteur degatVisiteur = new DegatVisiteur(10);
        guerrier.accepterVisiteur(degatVisiteur);

        assertEquals(60, guerrier.getArme().getDegat(), "Erreur: Le dégât de l'arme du guerrier devrait augmenter de 10 (50 + 10)");
    }

    @org.junit.jupiter.api.Test
    void visiterRoi() {
        Epee epee = new Epee(60, "Joyau", 15.0, 120);
        Roi roi = new Roi(120, 2, "Arthur", epee, 70, "Camelot");
        DegatVisiteur degatVisiteur = new DegatVisiteur(15);
        roi.accepterVisiteur(degatVisiteur);

        assertEquals(75, roi.getArme().getDegat(), "Erreur: Le dégât de l'arme du roi devrait augmenter de 15 (60 + 15)");
    }

    @org.junit.jupiter.api.Test
    void visiterSorcier() {
        Epee epee = new Epee(30, "Flamberge", 5.5, 80);
        Sorcier sorcier = new Sorcier(80, 3, "Merlin", epee, 90);
        DegatVisiteur degatVisiteur = new DegatVisiteur(5);
        sorcier.accepterVisiteur(degatVisiteur);

        assertEquals(35, sorcier.getArme().getDegat(), "Erreur: Le dégât de l'arme du sorcier devrait augmenter de 5 (30 + 5)");
    }

    @org.junit.jupiter.api.Test
    void visiterGuerisseur() {
        Epee epee = new Epee(20, "Épée de Lumière", 2.5, 50);
        Guerisseur guerisseur = new Guerisseur(90, 1, "Médicis", epee, 85);
        DegatVisiteur degatVisiteur = new DegatVisiteur(8);
        guerisseur.accepterVisiteur(degatVisiteur);

        assertEquals(28, guerisseur.getArme().getDegat(), "Erreur: Le dégât de l'arme du guérisseur devrait augmenter de 8 (20 + 8)");
    }

    @org.junit.jupiter.api.Test
    void getBonusDegat() {
        DegatVisiteur degatVisiteur = new DegatVisiteur(10);

        assertEquals(10, degatVisiteur.getBonusDegat(), "Erreur: La valeur du bonus de dégâts devrait être 10");
    }

    @org.junit.jupiter.api.Test
    void setBonusDegat() {
        DegatVisiteur degatVisiteur = new DegatVisiteur(10);
        degatVisiteur.setBonusDegat(20);

        assertEquals(20, degatVisiteur.getBonusDegat(), "Erreur: La valeur du bonus de dégâts devrait être mise à jour à 20");
    }
}
