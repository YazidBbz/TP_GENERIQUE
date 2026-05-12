package tp.generiques;

import java.util.List;

public class FormeUtils {

	public static void afficherSurfaces(List<?> formes) {
	    for (Object objet : formes) {
	        Forme forme = (Forme) objet;
	        System.out.println("Surface : " + forme.surface());
	    }
	}

    public static double sommerSurfaces(List<? extends Forme> formes) {
        double somme = 0;

        for (Forme forme : formes) {
            somme += forme.surface();
        }

        return somme;
    }

    public static void remplirCercles(List<? super Cercle> destination, int n) {
        for (int i = 0; i < n; i++) {
            destination.add(new Cercle(1.0));
        }
    }

    public static <T extends Forme> void copier(
            List<? extends T> source,
            List<? super T> destination) {

        for (T element : source) {
            destination.add(element);
        }

    }
}