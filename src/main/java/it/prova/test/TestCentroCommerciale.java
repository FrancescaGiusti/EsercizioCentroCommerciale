package it.prova.test;

import it.prova.model.*;

import java.util.ArrayList;
import java.util.List;

public class TestCentroCommerciale {
    public static void main(String[] args){
        //Test per aggiungere e rimuovere prodotti da un negozio di un centro commerciale
        //creazione del centro commerciale, negozi, lavoratori e items
        List<Negozio> negoziPortaDiRoma = new ArrayList<>();
        CentroCommerciale portaDiRoma = new CentroCommerciale("Porta di Roma S.r.l.", "Via Alberto Lionello, 201",negoziPortaDiRoma);
        List<Lavoratore> lavoratoriZara = new ArrayList<>();
        List<Item> itemsZara = new ArrayList<>();
        Negozio zara = new Negozio("Zara", "123456", lavoratoriZara, itemsZara, portaDiRoma);
        Lavoratore commessoZara = new Commesso("Mario", "Rossi", zara);
        lavoratoriZara.add(commessoZara);
        Lavoratore bossZara = new Boss("Ezio", "Moro", zara);
        lavoratoriZara.add(bossZara);
        Lavoratore personaleAmministrativoZara = new PersonaleAmministrativo("Carla", "Franchi", zara);
        lavoratoriZara.add(personaleAmministrativoZara);
        Item maglietta = new Item(zara, "018", "Maglietta", 25);
        itemsZara.add(maglietta);
        Item felpa = new Item(zara, "987", "Felpa", 40);
        itemsZara.add(felpa);
        negoziPortaDiRoma.add(zara);

        List<Lavoratore> lavoratoriCisalfa = new ArrayList<>();
        List<Item> itemsCisalfa = new ArrayList<>();
        Negozio cisalfa = new Negozio("Cisalfa", "789045", lavoratoriCisalfa, itemsCisalfa, portaDiRoma);
        negoziPortaDiRoma.add(cisalfa);
        Lavoratore commessoCisalfa = new Commesso("Maria", "Rossi", cisalfa);
        lavoratoriCisalfa.add(commessoCisalfa);
        Lavoratore bossCisalfa = new Boss("Ezia", "Moro", cisalfa);
        lavoratoriCisalfa.add(bossCisalfa);
        Lavoratore personaleAmministrativoCisalfa = new PersonaleAmministrativo("Carla", "Franchi", cisalfa);
        lavoratoriCisalfa.add(personaleAmministrativoCisalfa);
        Item leggings = new Item(cisalfa, "01999", "leggings", 45);
        itemsCisalfa.add(leggings);

        //inizializzazione dei due items da aggiungere o rimuovere dai negozi
        Item scarpe = new Item(cisalfa, "9658342'", "scarpe", 100);
        Item cappello = new Item(zara, "234", "Cappello", 15);

        //test dei metodi
        boolean result1 = zara.addToItems(commessoZara, cappello);
        System.out.println("Il commesso ha aggiunto l'item? " + result1);
        boolean result2 = zara.addToItems(bossZara, cappello);
        System.out.println("Il commesso ha aggiunto l'item? " + result2);
        boolean result3 = cisalfa.removeFromItems(commessoCisalfa, scarpe);
        System.out.println("Il commesso ha aggiunto l'item? " + result3);
        boolean result4 = cisalfa.removeFromItems(commessoCisalfa, leggings);
        System.out.println("Il commesso ha aggiunto l'item? " + result4);
        boolean result5 = cisalfa.removeFromItems(commessoZara, leggings);
        System.out.println("Il commesso ha aggiunto l'item? " + result5);
    }
}
