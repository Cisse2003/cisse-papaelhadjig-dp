package jeu.tests;

import jeu.arme.Epee;
import jeu.FabriquePersonnage;
import jeu.personnage.Guerrier;
import jeu.personnage.Roi;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FabriquePersonnageTest {
    @Test
    void testCreationGuerrier() {
        Guerrier guerrier = FabriquePersonnage.creerGuerrier("Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        assertNotNull(guerrier, "Erreur : Le guerrier n'a pas été créé.");
        assertEquals("Conan", guerrier.getNom());
    }

    @Test
    void testCreationRoi() {
        Roi roi = FabriquePersonnage.creerRoi("Arthur", new Epee(60, "Excalibur", 15.0, 120), 70, "Camelot");
        assertNotNull(roi, "Erreur : Le roi n'a pas été créé.");
        assertEquals("Camelot", roi.getRoyaume());
    }
}