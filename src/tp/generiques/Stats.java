package tp.generiques;

import java.util.List;
import java.util.NoSuchElementException;

public class Stats<T extends Number> {

    private List<T> valeurs;

    public Stats(List<T> valeurs) {
        if (valeurs == null || valeurs.isEmpty()) {
            throw new NoSuchElementException("La liste ne doit pas être vide");
        }

        this.valeurs = valeurs;
    }

    public double moyenne() {
        return somme(valeurs) / valeurs.size();
    }

    public T min() {
        T minimum = valeurs.get(0);

        for (T valeur : valeurs) {
            if (valeur.doubleValue() < minimum.doubleValue()) {
                minimum = valeur;
            }
        }

        return minimum;
    }

    public T max() {
        T maximum = valeurs.get(0);

        for (T valeur : valeurs) {
            if (valeur.doubleValue() > maximum.doubleValue()) {
                maximum = valeur;
            }
        }

        return maximum;
    }

    public double ecartType() {
        double moyenne = moyenne();
        double sommeCarres = 0;

        for (T valeur : valeurs) {
            double difference = valeur.doubleValue() - moyenne;
            sommeCarres += difference * difference;
        }

        return Math.sqrt(sommeCarres / valeurs.size());
    }

    public static <T extends Number> double somme(List<T> liste) {
        double total = 0;

        for (T valeur : liste) {
            total += valeur.doubleValue();
        }

        return total;
    }
}