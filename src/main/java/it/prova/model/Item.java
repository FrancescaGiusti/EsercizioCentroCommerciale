package it.prova.model;

public class Item {
    private Negozio negozio;
    private String codice;
    private String descrizione;
    private int prezzo;

    public Item(){}

    public Item(Negozio negozio, String codice, String descrizione, int prezzo){
        this.negozio = negozio;
        this.codice = codice;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
    }

    public Negozio getNegozio() {
        return negozio;
    }

    public void setNegozio(Negozio negozio) {
        this.negozio = negozio;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public int getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(int prezzo) {
        this.prezzo = prezzo;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) {
            return true;
        }
        if (!(o instanceof Item)){
            return false;
        }
        Item item = (Item) o;
        return this.codice.equals(((Item) o).getCodice());
    }
}
