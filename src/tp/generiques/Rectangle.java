package tp.generiques;

public class Rectangle extends Forme {

    double largeur;
    double hauteur;

    public Rectangle(double l, double h) {
        this.largeur = l;
        this.hauteur = h;
    }

    @Override
    public double surface() {
        return largeur * hauteur;
    }
}