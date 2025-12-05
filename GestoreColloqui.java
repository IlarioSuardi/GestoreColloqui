public class GestoreColloqui {
    private Colloquio[] colloqui;

    public GestoreColloqui() {
        colloqui = new Colloquio[5];
    }

    public void aggiungiColloquio(int turno, Colloquio c) {
        if (turno >= 1 && turno <= 4) {
            colloqui[turno] = c;
            System.out.println("colloquio per " + c.getNomeAlunno() + " inserito nel turno " + turno);
        }
        else {
            System.out.println("colloquio per " + c.getNomeAlunno() + ": turno non valido, inserire un turno tra 1 e 4");
        }
    }

    public void rimuoviColloquio(int turno, Colloquio c) {
        if (turno >= 1 && turno <= 4) {
            colloqui[turno] = null;
            System.out.println("colloquio per " + c.getNomeAlunno() + " rimosso dal turno " + turno);
        }
        else {
            System.out.println("turno non valido: inserire un turno tra 1 e 4");
        }
    }

    public void visualizzaColloqui() {
        System.out.println("LISTA COLLOQUI:");
        for (int i=1; i<5; i++){
            System.out.print("turno " + i + ": ");
            if (colloqui[i]==null) {
                System.out.println("LIBERO");
            } else {
                System.out.println(colloqui[i]);
            }
        }
    }
}