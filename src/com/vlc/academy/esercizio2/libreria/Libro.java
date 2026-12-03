package com.vlc.academy.esercizio2.libreria;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Libro {
    private final String titolo,autore;
    private final int anno;
    private final double prezzo;
    private final Editore editore;
    private int quantita;
    private final Map<Integer,Integer> venditeSettimana;
    private final Map<Integer,Integer> venditeMese;
    private int soglia,quantitaRiordino;
    private final List<Ordine> ordini=new ArrayList<>();

    public Map<Integer, Integer> getVenditeSettimana() {
        return venditeSettimana;
    }

    public Map<Integer, Integer> getVenditeMese() {
        return venditeMese;
    }

    public Libro(String titolo, String autore, int anno, double prezzo, Editore editore) {
        this.titolo = titolo;
        this.autore = autore;
        this.anno = anno;
        this.prezzo = prezzo;
        this.editore = editore;
        this.quantita = 0;
        this.soglia=-1;
        this.quantitaRiordino=-1;
        venditeSettimana = MapVenditeInitializer(52);
        venditeMese = MapVenditeInitializer(12);
    }

    public Libro(String titolo, String autore, int anno, double prezzo, Editore editore,int quantita) {
        this.titolo = titolo;
        this.autore = autore;
        this.anno = anno;
        this.prezzo = prezzo;
        this.editore = editore;
        this.quantita = quantita;
        this.soglia=-1;
        this.quantitaRiordino=-1;
        venditeSettimana = MapVenditeInitializer(52);
        venditeMese = MapVenditeInitializer(12);
    }

    private Map<Integer, Integer> MapVenditeInitializer(int weekOrMonth) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=1;i<=weekOrMonth;i++){
            map.put(i,0);
        }
        return map;

    }

    public String getTitolo() {
        return titolo;
    }

    public String getAutore() {
        return autore;
    }

    public int getAnno() {
        return anno;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public Editore getEditore(){
        return null;
    }

    public void setQuantita(int q){
        this.quantita = q;
    }
    
    public int getQuantita(){
        return quantita;
    }

    public void registraVendita (int settimana, int mese) throws VenditaNonValidaException {

        if(quantita<1){
            throw new VenditaNonValidaException("Vendita non valida: zero libri disponibili");

        }
       if(settimana<1|| settimana>52 || mese<1 || mese>12){
           throw new VenditaNonValidaException("Vendita non valida: data inserita non corretta");
       }

       int oldValue=venditeSettimana.get(settimana);
       venditeSettimana.put(settimana,oldValue+1);
       oldValue=venditeMese.get(mese);
       venditeMese.put(mese,oldValue+1);

       quantita=quantita-1;
       checkOrdinazione(quantita);

    }
    

    private void checkOrdinazione(int quantita)  {
        if(soglia==-1){
         //   System.out.println("Non hai impostato nessuna soglia,non posso sapere se devo riordinare");
            return;
        }
        if (quantita<soglia){
            Ordine e=new Ordine(editore,this,quantitaRiordino);
            ordini.add(e);
        }

    }

    public void setParametri(int soglia, int quantitaRiordino){
        if(soglia<0 || quantitaRiordino<0){
            throw new BadInputException("Soglia non valida");
        }

        this.soglia=soglia;
        this.quantitaRiordino=quantitaRiordino;
    }

    public List<Ordine> getOrdini() {
        return ordini;
    }

    @Override
    public String toString() {
        return "{Libro: " + titolo + ", autore=" + autore + " " + anno + "}";
    }
}
