package jeu.arme;

public class BaguetteMagique extends Arme{
    private int soin;

    public BaguetteMagique(int degat, String nom, double poids, int soin) {
        super(degat, nom, poids);
        this.soin = soin;
    }

    //Getter
    public int getSoin() {
        return soin;
    }

    //Setter
    public void setSoin(int soin) {
        this.soin = soin;
    }

}
