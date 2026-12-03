package com.vlc.academy.esercizio2.libreria;

public class Ordine {
    private static int serialeOrdini=0;
    private final Editore editore;
    private final Libro libro;
    private final int quantitaOrdinata;
    private boolean consegnato;
    private final int numero;

    public Ordine(Editore editore, Libro libro, int quantitaOrdinata) {
        this.editore = editore;
        this.libro = libro;
        this.quantitaOrdinata = quantitaOrdinata;
        this.consegnato = false;
        this.numero = serialeOrdini++;
    }

    public Editore getEditore() {
        return editore;
    }

    public Libro getLibro() {
        return libro;
    }

    public int getQuantita() {
        return quantitaOrdinata;
    }

    public boolean isConsegnato() {
        return consegnato;
    }

    public void Ricevuto(){ consegnato = true; }

    public int getNumero() {
        return numero;
    }


    @Override
    public String toString() {
        return "Ordine numero " + numero +"(" + libro.getTitolo()+")";
    }
}
