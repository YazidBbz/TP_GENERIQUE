package tp.generiques;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainForme {

    public static void main(String[] args) {

        List<Cercle> cercles = Arrays.asList(
                new Cercle(2.0),
                new Cercle(3.0)
        );

        List<Rectangle> rectangles = Arrays.asList(
                new Rectangle(4.0, 5.0),
                new Rectangle(2.0, 6.0)
        );

        System.out.println("Surfaces des cercles :");
        FormeUtils.afficherSurfaces(cercles);

        System.out.println("Surfaces des rectangles :");
        FormeUtils.afficherSurfaces(rectangles);

        System.out.println("Somme surfaces cercles : " + FormeUtils.sommerSurfaces(cercles));
        System.out.println("Somme surfaces rectangles : " + FormeUtils.sommerSurfaces(rectangles));

        List<Forme> formes = new ArrayList<Forme>();
        FormeUtils.remplirCercles(formes, 3);

        System.out.println("Liste après remplirCercles :");
        FormeUtils.afficherSurfaces(formes);

        List<Forme> destination = new ArrayList<Forme>();
        FormeUtils.copier(cercles, destination);

        System.out.println("Destination après copie :");
        FormeUtils.afficherSurfaces(destination);
    }
}