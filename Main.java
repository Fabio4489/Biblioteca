public class Main {
    public static void main(String[] args) {

        Libro l = new Libro("Il signore degli anelli", "J.R.R. Tolkien", 1954); 
        Libro l1 = new Libro("L'erede dell'Impero", "Timothy Zahn", 1991); 
        Libro l2 = new Libro("Uno nessuno centomila", "Luigi Pirandello", 1926); 
        Biblioteca b = new Biblioteca();
        b.addLibro(l);
        b.addLibro(l1);
        b.addLibro(l2);

        Libro risultatoRicerca = b.getLibrobyTitolo("L'erede dell'Impero");
        
        System.out.println(risultatoRicerca.getTitolo() +" "+ risultatoRicerca.getAutore() +" "+ risultatoRicerca.getAnno());
        
    }
}
