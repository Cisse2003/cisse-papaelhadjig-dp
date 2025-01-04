package jeu.tests;

import jeu.arme.Epee;
import jeu.personnage.Guerrier;
import jeu.strategie.StrategieAgressif;
import jeu.strategie.StrategieDefensif;
import jeu.strategie.StrategieNeutre;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StrategieCombatTest {
    @Test
    void testComportementAgressif() {
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        guerrier.setComportementCombat(new StrategieAgressif());

        int degatsInfliges = guerrier.attaquer();
        guerrier.subirAttaque(40);

        assertEquals(120, degatsInfliges, "Erreur : Les dégâts infligés devraient être augmentés de 50% (80 * 1.5)");
        assertEquals(40, guerrier.getPointsDeVie(), "Erreur : Les dégâts subis devraient être augmentés de 50% (40 * 1.5)");
    }

    @Test
    void testComportementDefensif() {
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        guerrier.setComportementCombat(new StrategieDefensif());

        int degatsInfliges = guerrier.attaquer();
        guerrier.subirAttaque(40);
        assertEquals(60, degatsInfliges, "Erreur : Les dégâts infligés devraient être réduits de 25% (80 * 0.75)");
        assertEquals(70, guerrier.getPointsDeVie(), "Erreur : Les dégâts subis devraient être réduits de 25% (40 * 0.75)");
    }

    @Test
    void testComportementNeutre() {
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        guerrier.setComportementCombat(new StrategieNeutre());

        int degatsInfliges = guerrier.attaquer();
        guerrier.subirAttaque(40);

        assertEquals(80, degatsInfliges, "Erreur : Les dégâts infligés devraient être normaux (80)");
        assertEquals(60, guerrier.getPointsDeVie(), "Erreur : Les dégâts subis devraient être normaux (40)");
    }
}