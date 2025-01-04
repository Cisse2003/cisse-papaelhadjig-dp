package jeu;

import jeu.arme.Arme;
import jeu.personnage.Guerisseur;
import jeu.personnage.Guerrier;
import jeu.personnage.Roi;
import jeu.personnage.Sorcier;

public class FabriquePersonnage {
    public static Guerrier creerGuerrier(String nom, Arme arme, int force) {
        return new Guerrier(100, 1, nom, arme, force);
    }

    public static Roi creerRoi(String nom, Arme arme, int force, String royaume) {
        return new Roi(120, 2, nom, arme, force, royaume);
    }

    public static Sorcier creerSorcier(String nom, Arme arme, int intelligence) {
        return new Sorcier(80, 3, nom, arme, intelligence);
    }
    
    public static Guerisseur creerGuerisseur(String nom, Arme arme, int sagesse) {
        return new Guerisseur(90, 1, nom, arme, sagesse);
    }
}