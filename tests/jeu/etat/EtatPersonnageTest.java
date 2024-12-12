package jeu.etat;

import jeu.Epee;
import jeu.Guerrier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EtatPersonnageTest {

    @Test
    void testChangementEtat() {
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);

        guerrier.executerAttaque(); // Appelle executerAttaque au lieu de attaquer
        guerrier.setEtat(new EtatEndormi());
        guerrier.executerAttaque(); // Ne peut pas attaquer
        guerrier.seReposer();

        guerrier.setEtat(new EtatBlesse());
        guerrier.executerAttaque(); // Attaque affaiblie
        guerrier.seReposer();
    }

}