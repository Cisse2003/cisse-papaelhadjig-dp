package jeu.tests;

import static org.junit.jupiter.api.Assertions.*;

import jeu.Configuration;
import org.junit.jupiter.api.Test;

class ConfigurationTest {
    @Test
    void testInstanceUnique() {
        Configuration param1 = Configuration.getInstance();
        Configuration param2 = Configuration.getInstance();
        assertSame(param1, param2, "Erreur : Les deux instances devraient être identiques (singleton).");
    }

    @Test
    void testProprieteNiveauDifficulte() {
        Configuration param = Configuration.getInstance();
        param.setNiveauDifficulte(4);
        assertEquals(4, param.getNiveauDifficulte(), "Erreur : Le niveau de difficulté devrait être 4.");
    }

    @Test
    void testProprieteTailleMaxEquipe() {
        Configuration param = Configuration.getInstance();
        param.setTailleMaxEquipe(7);
        assertEquals(7, param.getTailleMaxEquipe(), "Erreur : La taille maximale d'équipe devrait être 7.");
    }
}