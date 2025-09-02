package Models;
public class Libro {
    private String titolo;
    private String autore;
    private int anno;
    private boolean prestito = false;

    public Libro(){}
    public Libro(String titolo, String autore, int anno, boolean prestito){
        this.titolo = titolo;
        this.autore = autore;
        this.anno = anno;
        this.prestito = prestito;
    }

    public String getTitolo(){ return titolo; }
    public void setTitolo(String newTitolo){ this.titolo = newTitolo; }

    public String getAutore(){ return autore; }
    public void setAutore(String newAutore){ this.autore = newAutore; }

    public int getAnno(){ return anno; }
    public void setAnno(int newAnno){ this.anno = newAnno; }
    
    public boolean getPrestito(){ return prestito; }
    public void setPrestito(boolean newPrestito){ this.prestito = newPrestito; }

}
