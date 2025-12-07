package it.prova.model;

public class PersonaleAmministrativo extends Lavoratore{

    public PersonaleAmministrativo(String nome, String cognome, Negozio negozio) {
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
        return false;
    }

    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }
        if (!(o instanceof PersonaleAmministrativo)){
            return false;
        }
        PersonaleAmministrativo personaleAmm = (PersonaleAmministrativo) o;
        return this.nome.equals(personaleAmm.getNome()) && this.cognome.equals(personaleAmm.getCognome()) && this.negozio.equals(personaleAmm.getNegozio());
    }
}

