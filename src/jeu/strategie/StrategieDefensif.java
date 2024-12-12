package jeu.strategie;

public class StrategieDefensif implements StrategieCombat {
    @Override
    public int attaquer(int force) {
        return (int) (force * 0.75); // Inflige 25% de dégâts en moins
    }

    @Override
    public int subirDegats(int degats) {
        return  (int) (degats * 0.75);  // Subit 25% de dégâts en moins
    }
}
