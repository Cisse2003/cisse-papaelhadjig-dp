package jeu;

public class Configuration {
    private static Configuration instance; // Instance unique
    private int niveauDifficulte;
    private int tailleMaxEquipe;

    private Configuration() {
        this.niveauDifficulte = 1;
        this.tailleMaxEquipe = 5;
    }

    public static synchronized Configuration getInstance() {
        if (instance == null) {
            instance = new Configuration();
        }
        return instance;
    }

    // Getters & Setters
    public int getNiveauDifficulte() {
        return niveauDifficulte;
    }

    public void setNiveauDifficulte(int niveauDifficulte) {
        this.niveauDifficulte = niveauDifficulte;
    }

    public int getTailleMaxEquipe() {
        return tailleMaxEquipe;
    }

    public void setTailleMaxEquipe(int tailleMaxEquipe) {
        this.tailleMaxEquipe = tailleMaxEquipe;
    }
}
