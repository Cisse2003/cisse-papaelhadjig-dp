package jeu;

import jeu.arme.Epee;
import jeu.etat.EtatEndormi;
import jeu.personnage.Guerrier;
import jeu.personnage.Personnage;
import jeu.personnage.Roi;
import jeu.personnage.Sorcier;
import jeu.strategie.StrategieDefensif;

public class Main {
    public static void main(String[] args) {
        // Initialisation du jeu
        JeuFacade jeu = new JeuFacade("Les Héros");

        // Création de personnages avec détails complets
        Guerrier guerrier = new Guerrier(100, 1, "Conan", new Epee(50, "Durandal", 12.5, 100), 80);
        Sorcier sorcier = new Sorcier(80, 3, "Merlin", new Epee(30, "Flamberge", 5.5, 80), 90);
        Roi roi = new Roi(120, 2, "Arthur", new Epee(60, "Excalibur", 15.0, 120), 70, "Camelot");

        // Ajout des personnages à l'équipe
        jeu.ajouterMembre(guerrier);
        jeu.ajouterMembre(sorcier);
        jeu.ajouterMembre(roi);

        // Afficher l'équipe complète
        System.out.println("=== Équipe Initiale ===");
        afficherDetailsEquipe(jeu);

        // Premier tour : Lancer une attaque collective
        System.out.println("\n=== Tour 1 : Attaque Collective ===");
        jeu.lancerAttaque();

        // Modifier le comportement de combat de Conan
        System.out.println("\n=== Conan Adopte une Stratégie Défensive ===");
        guerrier.setComportementCombat(new StrategieDefensif());
        jeu.lancerAttaque();
        afficherDetailsEquipe(jeu);

        // Modifier l'état de Merlin à Endormi
        System.out.println("\n=== Merlin Passe à l'État Endormi ===");
        sorcier.setEtat(new EtatEndormi());
        jeu.lancerAttaque();
        afficherDetailsEquipe(jeu);

        // Suppression de Merlin
        System.out.println("\n=== Suppression de Merlin de l'Équipe ===");
        jeu.supprimerMembre(sorcier);
        afficherDetailsEquipe(jeu);

        // Final : Nouvelle attaque après suppression
        System.out.println("\n=== Tour Final : Nouvelle Attaque ===");
        jeu.lancerAttaque();
        afficherDetailsEquipe(jeu);
    }

    // Méthode pour afficher les détails complets des membres de l'équipe
    private static void afficherDetailsEquipe(JeuFacade jeu) {
        System.out.println("Équipe : " + jeu.getEquipe().getNom());
        for (ComposantEquipe membre : jeu.getEquipe().getMembres()) {
            if (membre instanceof Personnage) {
                Personnage personnage = (Personnage) membre;
                System.out.println("- Nom : " + personnage.getNom());
                System.out.println("  Points de Vie : " + personnage.getPointsDeVie());
                System.out.println("  Niveau : " + personnage.getNiveau());
                if (personnage instanceof Guerrier) {
                    System.out.println("  Force : " + ((Guerrier) personnage).getForce());
                } else if (personnage instanceof Sorcier) {
                    System.out.println("  Intelligence : " + ((Sorcier) personnage).getIntelligence());
                } else if (personnage instanceof Roi) {
                    System.out.println("  Force : " + ((Roi) personnage).getForce());
                    System.out.println("  Royaume : " + ((Roi) personnage).getRoyaume());
                }
                System.out.println("  Arme : " + personnage.getArme().getNom() +
                        " (Dégâts : " + personnage.getArme().getDegat() + ")");
                System.out.println();
            }
        }
    }
}
