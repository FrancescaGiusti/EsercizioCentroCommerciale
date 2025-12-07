package it.prova.model;

public class Commesso extends Lavoratore{

    public Commesso(String nome, String cognome, Negozio negozio) {
        super(nome, cognome, negozio);
    }

    @Override
    public boolean handleItemAdd(Item item) {
        if(this.getNegozio().getItems().contains(item)){
            System.out.println("Il negozio già contiene quello stesso item");
            return false;
        }
        this.getNegozio().getItems().add(item);
        return true;
    }

    @Override
    public boolean handleItemRemove(Item item) {
        if (this.getNegozio().getItems().contains(item)) {
            this.getNegozio().getItems().remove(item);
            return true;
        }
        System.out.println("Il negozio non contiene quell'item, e quindi non è possibile rimioverlo");
        return false;
    }

    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }
        if (!(o instanceof Commesso)){
            return false;
        }
        Commesso commesso = (Commesso) o;
        return this.nome.equals(commesso.getNome()) && this.cognome.equals(commesso.getCognome()) && this.negozio.equals(commesso.getNegozio());
    }
}
