package tp.generiques;

import java.util.Arrays;
import java.util.List;

public class MainStats {

    public static void main(String[] args) {

        List<Integer> notes = Arrays.asList(10, 15, 20, 5);

        Stats<Integer> stats = new Stats<Integer>(notes);

        System.out.println("Liste : " + notes);
        System.out.println("Moyenne : " + stats.moyenne());
        System.out.println("Minimum : " + stats.min());
        System.out.println("Maximum : " + stats.max());
        System.out.println("Écart-type : " + stats.ecartType());
        System.out.println("Somme : " + Stats.somme(notes));
    }
}