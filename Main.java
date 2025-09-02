import java.util.List;

public class Main {
    public static void main(String[] args) {

        Libro l = new Libro("ciao", "sono", 1234); 
        Biblioteca b = new Biblioteca();
        b.addLibro(l);

        List<Libro> libri = b.getLibri();
        for(Libro lib: libri){
            System.out.println(lib.getTitolo() +" "+ lib.getAutore() +" "+ lib.getAnno());
        }
    }
}
