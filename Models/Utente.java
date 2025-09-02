package Models;
public class Utente {

    private String nome;
    private int id;

    public Utente(){}
    public Utente (String nome, int id) {  
        this.nome = nome;
        this.id = id;
    }

    public void setNome(String newNome){ this.nome = newNome; }
    public String getNome(){ return nome; }

    public void setId(int newId){ this.id = newId; }
    public int getId(){ return id; }

}
