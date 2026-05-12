package tp.generiques;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Pile<T> {

    private List<T> elements = new ArrayList<T>();

    public void empiler(T element) {
        elements.add(element);
    }

    public T depiler() {
        if (estVide()) {
            throw new NoSuchElementException("La pile est vide");
        }

        return elements.remove(elements.size() - 1);
    }

    public T sommet() {
        if (estVide()) {
            throw new NoSuchElementException("La pile est vide");
        }

        return elements.get(elements.size() - 1);
    }

    public boolean estVide() {
        return elements.isEmpty();
    }

    public int taille() {
        return elements.size();
    }

    @Override
    public String toString() {
        String resultat = "[";

        for (int i = elements.size() - 1; i >= 0; i--) {
            resultat += elements.get(i);

            if (i != 0) {
                resultat += " | ";
            }
        }

        resultat += "]";
        return resultat;
    }
}