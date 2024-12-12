package jeu.strategie;

public class StrategieNeutre implements StrategieCombat {
    @Override
    public int attaquer(int force) {
        return force; // Inflige des dégats normaux
    }

    @Override
    public int subirDegats(int degats) {
        return degats; // Subit des dégats normaux
    }
}
