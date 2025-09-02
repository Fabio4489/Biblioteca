import java.util.*;

public class Biblioteca {
        
    List<Libro> libreria = new ArrayList<>();

    //  aggiungere un libro

    public void addLibro(Libro libro){
        libreria.add(libro);
    }

    //  visualizzare l’elenco dei libri secondo il nome.
    public List<Libro> getLibrobyTitolo(String Titolo){
        List<Libro> libriTitolo = new ArrayList<>();
        for(Libro l: libreria){
            if(l.getTitolo().equalsIgnoreCase(Titolo)){
                libriTitolo.add(l);
            }
        }
        return libriTitolo;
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

    
    // contollo e restituzione libro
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
}
