package tp.generiques;

public class MainPaire {

    public static void main(String[] args) {

        Paire<String, Integer> paire1 = new Paire<String, Integer>("Alice", 42);
        System.out.println(paire1);

        Paire<Integer, String> paireInversee = Paire.inverser(paire1);
        System.out.println(paireInversee);

        Paire<Double, Boolean> paire2 = new Paire<Double, Boolean>(3.14, true);
        System.out.println(paire2);

        System.out.println(
            paire1.getPremier().getClass().getSimpleName()
            + " — "
            + paire1.getSecond().getClass().getSimpleName()
        );
    }
}