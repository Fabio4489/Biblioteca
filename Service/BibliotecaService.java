package Service;
import java.util.*;
import Models.Libro;

public class BibliotecaService {
        
    List<Libro> libreria = new ArrayList<>();

    //  aggiungere un libro

    public void addLibro(Libro libro){
        libreria.add(libro);
    }

    // visualizzare tutti i libri non prenotati
    public List<Libro> getLibri(){
        List<Libro> libriPrenotabili = new ArrayList<>();
        for(Libro l: libreria){
            if(l.getPrestito() == false){
                libriPrenotabili.add(l);
            }
        }
        return libriPrenotabili;
    }

    // contollo e prenotazione libro
    public void prenotaLibro(String Titolo){
        for(Libro l: libreria){
            if(l.getTitolo().equalsIgnoreCase(Titolo)){
                if(l.getPrestito() == false){
                    l.setPrestito(true);
                    System.out.println("Il libro " + Titolo + " è prenotato da te.");
                }else{
                    System.out.println("Il libro " + Titolo + " non è prenotabile.");
                }
            }
        }
    }

    // contollo e restituzione del libro se prenotato
    public void restituisciLibro(String Titolo){
        for(Libro l: libreria){
            if(l.getTitolo() == Titolo){
                if(l.getPrestito() == true){
                    l.setPrestito(false);
                    System.out.println("Il libro " + Titolo + " è stato riconsegnato.");
                }
            }
        }
    }
    
    //  visualizzare l’elenco dei libri secondo il nome.
    public List<Libro> getLibroByTitolo(String Titolo){
        List<Libro> libriTitolo = new ArrayList<>();
        for(Libro l: libreria){
            if(l.getTitolo().equalsIgnoreCase(Titolo)){
                libriTitolo.add(l);
            }
        }
        return libriTitolo;
    }
}
