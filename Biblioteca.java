import java.util.*;

public class Biblioteca {
        
    List<Libro> libreria = new ArrayList<>();

    //  aggiungere un libro

    public void addLibro(Libro libro){
        libreria.add(libro);
    }

    //  visualizzare l’elenco dei libri presenti.

    public List<Libro> getLibri(){
        return libreria;
    }


}
