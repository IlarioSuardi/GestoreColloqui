public class GestoreColloqui {
    private Colloquio[] colloqui;

    public GestoreColloqui() {
        colloqui = new Colloquio[4];
    }

    public void aggiungiColloquio(int turno, Colloquio c) {
        if (turno >= 0 && turno < 4) {
            colloqui[turno] = c;
            System.out.println("colloquio inserito nel turno " + turno);
        }
    }

    public void rimuoviColloquio(int turno) {
        if (turno >= 0 && turno < 4) {
            colloqui[turno] = null;
            System.out.println("colloquio rimosso dal turno " + turno);
        }
    }

    public void visualizzaColloqui() {
        System.out.println("LISTA COLLOQUI:");
        for (int i=0; i<4; i++){
            System.out.print("turno " + i + ": ");
            if (colloqui[i]==null) {
                System.out.println("LIBERO");
            } else {
                System.out.println(colloqui[i]);
            }
        }
    }
}

