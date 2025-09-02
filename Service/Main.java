package Service;
import java.util.List;
import Models.Libro;

public class Main {
    public static void main(String[] args) {
        // creazione biblioteca
        BibliotecaService b = new BibliotecaService();
        
        // creazione libri
        Libro l = new Libro("Il signore degli anelli", "J.R.R. Tolkien", 1954, false); 
        Libro l1 = new Libro("L'erede dell'Impero", "Timothy Zahn", 1991, true); 
        Libro l2 = new Libro("Uno nessuno centomila", "Luigi Pirandello", 1926, false); 
        
        // aggiungiamo i libri nella libreria
        b.addLibro(l);
        b.addLibro(l1);
        b.addLibro(l2);

        // veedre tutti i libri disponibili
        List<Libro> tuttiILibri = b.getLibri();
        System.out.println("I libri disponibili sono: ");
        for(Libro lib: tuttiILibri){
            System.out.println( " - " + lib.getTitolo() +", "+ lib.getAutore() +", "+ lib.getAnno() +".");
        }
        System.out.println();
        // provare a prenotare il libro 
        b.prenotaLibro("L'erede dell'Impero");
        
        // provare a restituire il libro 
        b.restituisciLibro("L'erede dell'Impero");
        
        System.out.println();
        // trovare il libro dal nome 
        List<Libro> LibriTitolo = b.getLibroByTitolo("L'erede dell'Impero");
        // stampa del libro
        System.out.println("I libri con il titolo scelto sono: ");
        for(Libro lib: LibriTitolo){
            System.out.println(lib.getTitolo() +", "+ lib.getAutore() +", "+ lib.getAnno() + ".");
        }
    }
}
