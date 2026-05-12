package tp.generiques;

public class MainPile {

    public static void main(String[] args) {

        Pile<Integer> pile = new Pile<Integer>();

        pile.empiler(1);
        pile.empiler(2);
        pile.empiler(3);
        pile.empiler(4);
        pile.empiler(5);

        System.out.println("Pile : " + pile);

        int valeurRetiree = pile.depiler();
        System.out.println("Valeur retirée : " + valeurRetiree);
        System.out.println("Pile après dépilage : " + pile);

        Pile<Integer> pileInversee = PileUtils.inverser(pile);

        System.out.println("Pile inversée : " + pileInversee);
        System.out.println("Pile originale : " + pile);
    }
}