public class Colloquio{
    private String nomeAlunno;
    private String nomeGenitore;
    private String classe;

    public String getNomeAlunno() {
        return nomeAlunno;
    }

    public String getNomeGenitore() {
        return nomeGenitore;
    }

    public String getClasseStudente() {
        return classe;
    }

    public void setNomeAlunno(String nome) {
        this.nomeAlunno = nome;
    }

    public void setNomeGenitore(String nome) {
        this.nomeGenitore = nome;
    }

    public void setClasseStudente(String classe) {
        this.classe = classe;
    }

    public Colloquio(){
        nomeAlunno=null;
        nomeGenitore=null;
        classe=null;
    }

    public Colloquio(String nomeAlunno, String nomeGenitore, String classe) {
        this.nomeAlunno = nomeAlunno;
        this.nomeGenitore=nomeGenitore;
        this.classe = classe;
    }

    public String toString() {
        return "Colloquio (nomeAlunno= " + nomeAlunno + ", nomeGenitore= " + nomeGenitore + ", classe= " + classe + ")";
    }
}

