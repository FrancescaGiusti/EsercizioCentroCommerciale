package it.prova.model;

public class Boss extends  Lavoratore{

    public Boss(String nome, String cognome, Negozio negozio) {
        super(nome, cognome, negozio);
    }

    @Override
    public boolean handleItemAdd(Item item) {
        return false;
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
        if (!(o instanceof Boss)){
            return false;
        }
        Boss boss = (Boss) o;
        return this.nome.equals(boss.getNome()) && this.cognome.equals(boss.getCognome()) && this.negozio.equals(boss.getNegozio());
    }
}
