public class Main {
    public static void main(String[] args) {
        GestoreColloqui gestore = new GestoreColloqui();

        Colloquio c1 = new Colloquio("Ilario Suardi","Marco Suardi", "4IE");
        Colloquio c2 = new Colloquio("Davide Paternò", "Giuliano Paternò", "4IE");
        Colloquio c3 = new Colloquio( "Rebecca Mauri", "Chiara Maffioletti", "3C");
        Colloquio c4 = new Colloquio( "Alessia Franchini", "Laura Cattaneo", "2F");
        Colloquio c5 = new Colloquio( "Federico Mazzoleni", "Genni Capelli", "4IE");


        gestore.aggiungiColloquio(1, c1);
        gestore.aggiungiColloquio(2, c2);
        gestore.aggiungiColloquio(3, c3);
        gestore.aggiungiColloquio(4, c4);
        gestore.aggiungiColloquio(5, c5);


        gestore.visualizzaColloqui();

        gestore.rimuoviColloquio(2, c2);

        gestore.visualizzaColloqui();

    }
}