import java.util.*;

public class Biblioteca {
        
    List<Libro> libreria = new ArrayList<>();

    //  aggiungere un libro

    public void addLibro(Libro libro){
        libreria.add(libro);
    }

    //  visualizzare l’elenco dei libri presenti.

    public Libro getLibrobyTitolo(String Titolo){
        Libro risultatoRicerca = null;
        for(Libro l: libreria){
            if(l.getTitolo() == Titolo){
                risultatoRicerca = l;
            }
        }
        return risultatoRicerca;
    }


    // ricerca libro per titolo
    // Eliminare la funzione di visualizzazione completa dell’elenco

}
