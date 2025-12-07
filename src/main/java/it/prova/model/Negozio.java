package it.prova.model;

import java.util.ArrayList;
import java.util.List;

public class Negozio {
    private String ragioneSociale;
    private String partitaIva;
    List<Lavoratore> lavoratori = new ArrayList<>();
    List<Item> items = new ArrayList<>();
    private CentroCommerciale centroCommerciale;

    public Negozio(){}

    public Negozio(String ragioneSociale, String partitaIva, List<Lavoratore> lavoratori, List<Item> item, CentroCommerciale centroCommerciale) {
        this.ragioneSociale = ragioneSociale;
        this.partitaIva = partitaIva;
        this.lavoratori = lavoratori;
        this.items = item;
        this.centroCommerciale = centroCommerciale;
    }

    public String getRagioneSociale() {
        return ragioneSociale;
    }

    public void setRagioneSociale(String ragioneSociale) {
        this.ragioneSociale = ragioneSociale;
    }

    public String getPartitaIva() {
        return partitaIva;
    }

    public void setPartitaIva(String partitaIva) {
        this.partitaIva = partitaIva;
    }

    public List<Lavoratore> getLavoratori() {
        return lavoratori;
    }

    public void setLavoratori(List<Lavoratore> lavoratori) {
        this.lavoratori = lavoratori;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public CentroCommerciale getCentroCommerciale() {
        return centroCommerciale;
    }

    public void setCentroCommerciale(CentroCommerciale centroCommerciale) {
        this.centroCommerciale = centroCommerciale;
    }

    public boolean addToItems(Lavoratore lavoratore, Item item){
       if (!(this.getLavoratori().contains(lavoratore))){
           System.out.println("Il lavoratore non lavora in questo negozio");
           return false;
       }
        return lavoratore.handleItemAdd(item);
    }

    public boolean removeFromItems(Lavoratore lavoratore, Item item){
        if (!(this.getLavoratori().contains(lavoratore))){
            System.out.println("Il lavoratore non lavora in questo negozio");
            return false;
        }
        return lavoratore.handleItemRemove(item);
    }

    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }
        if (!(o instanceof Negozio)){
            return false;
        }
        Negozio negozio = (Negozio) o;
        return this.ragioneSociale.equals(negozio.getRagioneSociale()) && this.centroCommerciale.equals(negozio.getCentroCommerciale());
    }
}
