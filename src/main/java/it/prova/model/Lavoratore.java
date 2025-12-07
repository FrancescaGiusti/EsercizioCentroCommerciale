package it.prova.model;

public abstract class Lavoratore {
    protected String nome;
    protected String cognome;
    protected Negozio negozio;

    public Lavoratore(){}

    public Lavoratore(String nome, String cognome, Negozio negozio){
        this.nome = nome;
        this.cognome = cognome;
        this.negozio = negozio;
    }

    public String getNome(){
        return this.nome;
    }

    public String getCognome(){
        return this.cognome;
    }

    public Negozio getNegozio(){
        return this.negozio;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setCognome(String cognome){
        this.cognome = cognome;
    }

    public void setNegozio(Negozio negozio){
        this.negozio = negozio;
    }

    public abstract boolean handleItemAdd(Item item);
    public abstract boolean handleItemRemove(Item item);
}
