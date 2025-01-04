package jeu.tests;

import jeu.*;
import jeu.arme.Epee;
import jeu.personnage.Guerisseur;
import jeu.personnage.Guerrier;
import jeu.personnage.Sorcier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EquipeTest {

    @Test
    void testAjouterEtRetirerMembre() {
        Equipe equipe = new Equipe("Les Héros");
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        equipe.ajouterMembre(guerrier);

        assertTrue(equipe.getMembres().contains(guerrier), "Erreur : Le guerrier devrait être un membre de l'équipe.");

        equipe.retirerMembre(guerrier);

        assertFalse(equipe.getMembres().contains(guerrier), "Erreur : Le guerrier ne devrait plus être un membre de l'équipe.");
    }

    @Test
    void testVisiteurSurEquipe() {
        Equipe equipe = new Equipe("Les Magiciens");
        Sorcier sorcier = new Sorcier(80, 3, "Merlin", new Epee(30, "Flamberge", 5.5, 80), 90);
        Guerisseur guerisseur = new Guerisseur(90, 1, "Médicis", new Epee(20, "Épée de Lumière", 2.5, 50), 85);
        equipe.ajouterMembre(sorcier);
        equipe.ajouterMembre(guerisseur);
        DegatVisiteur degatVisiteur = new DegatVisiteur(10);
        equipe.accepterVisiteur(degatVisiteur);

        assertEquals(40, sorcier.getArme().getDegat(), "Erreur : Les dégâts de l'arme du sorcier devraient augmenter de 10 (30 + 10).");
        assertEquals(30, guerisseur.getArme().getDegat(), "Erreur : Les dégâts de l'arme du guérisseur devraient augmenter de 10 (20 + 10).");
    }

}