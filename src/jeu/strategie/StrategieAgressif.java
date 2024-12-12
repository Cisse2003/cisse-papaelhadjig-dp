package jeu.strategie;

public class StrategieAgressif implements StrategieCombat {

    @Override
    public int attaquer(int force) {
        return (int) (force * 1.5);  // Inflige 50% de dégats supplémentaires
    }

    @Override
    public int subirDegats(int degats) {
        return (int) (degats * 1.5); // Subit 50% de dégats supplémentaires
    }
}
