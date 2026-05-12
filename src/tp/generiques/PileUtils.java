package tp.generiques;

public class PileUtils {

    public static <T> Pile<T> inverser(Pile<T> source) {
        Pile<T> copie = new Pile<T>();
        Pile<T> resultat = new Pile<T>();

        while (!source.estVide()) {
            T element = source.depiler();
            copie.empiler(element);
            resultat.empiler(element);
        }

        while (!copie.estVide()) {
            source.empiler(copie.depiler());
        }

        return resultat;
    }
}