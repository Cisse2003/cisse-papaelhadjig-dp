package jeu.tests;

import jeu.*;
import jeu.arme.Epee;
import jeu.personnage.Guerisseur;
import jeu.personnage.Guerrier;
import jeu.personnage.Roi;
import jeu.personnage.Sorcier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NiveauVisiteurTest {

    @Test
    void visiterGuerrier() {
        Epee epee = new Epee(50, "Durandal", 12.5, 100);
        Guerrier guerrier = new Guerrier(100, 1, "Conan", epee, 80);
        NiveauVisiteur niveauVisiteur = new NiveauVisiteur(1);

        guerrier.accepterVisiteur(niveauVisiteur);

        assertEquals(2, guerrier.getNiveau(), "Erreur: Le niveau du guerrier devrait augmenter de 1 (1 + 1)");
    }

    @Test
    void visiterRoi() {
        Epee epee = new Epee(60, "Joyau", 15.0, 120);
        Roi roi = new Roi(120, 2, "Arthur", epee, 70, "Camelot");
        NiveauVisiteur niveauVisiteur = new NiveauVisiteur(2);

        roi.accepterVisiteur(niveauVisiteur);

        assertEquals(4, roi.getNiveau(), "Erreur: Le niveau du roi devrait augmenter de 2 (2 + 2)");
    }

    @Test
    void visiterSorcier() {
        Epee epee = new Epee(30, "Flamberge", 5.5, 80);
        Sorcier sorcier = new Sorcier(80, 3, "Merlin", epee, 90);
        NiveauVisiteur niveauVisiteur = new NiveauVisiteur(1);

        sorcier.accepterVisiteur(niveauVisiteur);

        assertEquals(4, sorcier.getNiveau(), "Erreur: Le niveau du sorcier devrait augmenter de 1 (3 + 1)");
    }

    @Test
    void visiterGuerisseur() {
        Epee epee = new Epee(20, "Épée de Lumière", 2.5, 50);
        Guerisseur guerisseur = new Guerisseur(90, 1, "Médicis", epee, 85);
        NiveauVisiteur niveauVisiteur = new NiveauVisiteur(3);

        guerisseur.accepterVisiteur(niveauVisiteur);

        assertEquals(4, guerisseur.getNiveau(), "Erreur: Le niveau du guérisseur devrait augmenter de 3 (1 + 3)");
    }

    @Test
    void getNiveau() {
        NiveauVisiteur niveauVisiteur = new NiveauVisiteur(2);

        assertEquals(2, niveauVisiteur.getNiveau(),
                "La valeur du bonus de niveau devrait être 2");
    }

    @Test
    void setNiveau() {
        NiveauVisiteur niveauVisiteur = new NiveauVisiteur(1);

        niveauVisiteur.setNiveau(3);

        assertEquals(3, niveauVisiteur.getNiveau(),
                "La valeur du bonus de niveau devrait être mise à jour à 3");
    }
}