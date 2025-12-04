public class Main {
    public static void main(String[] args) {
        GestoreColloqui gestore = new GestoreColloqui();

        Colloquio c1 = new Colloquio("Ilario Suardi","Marco Suardi", "4IE");
        Colloquio c2 = new Colloquio("Davide Paternò", "Giuliano Paternò", "4IE");
        Colloquio c3 = new Colloquio( "Rebecca Mauri", "Chiara Maffioletti", "3C");
        Colloquio c4 = new Colloquio( "Alessia Franchini", "Laura Cattaneo", "2F");


        gestore.aggiungiColloquio(0, c1);
        gestore.aggiungiColloquio(1, c2);
        gestore.aggiungiColloquio(2, c3);
        gestore.aggiungiColloquio(3, c4);


        gestore.visualizzaColloqui();

        gestore.rimuoviColloquio(1);

        gestore.visualizzaColloqui();

    }
}