package com.vlc.academy.esercizio2.libreria;

import java.util.ArrayList;
import java.util.List;

public class Libro {
    private final String titolo;
    private final String autore;
    private final int anno;
    private final double prezzo;
    private final Editore editore;
    private int quantita;
    private List<Vendita> vendite=new ArrayList<>();
    private int soglia;
    private int quantitaRiordino;

    public Libro(String titolo, String autore, int anno, double prezzo, Editore editore) {
        this.titolo = titolo;
        this.autore = autore;
        this.anno = anno;
        this.prezzo = prezzo;
        this.editore = editore;
        this.quantita = 0;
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

        vendite.add(new Vendita(settimana,mese));
        quantita=quantita-1;

        checkOrdinazione(quantita);

    }

    private void checkOrdinazione(int quantita)  {
        if (quantita<soglia){
            Ordine e=new Ordine(editore,this,quantitaRiordino,generaNumeroOrdinazione());
        }

    }

    private int generaNumeroOrdinazione() {
        return 0;
    }

    public List<Vendita> getVendite() {
        return vendite;
    }

    public void setParametri(int soglia, int quantitaRiordino){
        this.soglia=soglia;
        this.quantitaRiordino=quantitaRiordino;
    }
}
