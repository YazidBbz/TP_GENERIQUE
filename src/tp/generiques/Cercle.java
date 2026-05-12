package tp.generiques;

public class Cercle extends Forme {

    double rayon;

    public Cercle(double r) {
        this.rayon = r;
    }

    @Override
    public double surface() {
        return Math.PI * rayon * rayon;
    }
}