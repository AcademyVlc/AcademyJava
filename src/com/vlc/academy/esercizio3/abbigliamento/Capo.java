package com.vlc.academy.esercizio3.abbigliamento;

public class Capo {
	Modello modello;
	Materiale materiale;
	Colore colore;

    public Capo(Materiale materiale, Modello modello, Colore colore) {
        if(materiale==null || colore==null || modello==null) throw new IllegalArgumentException();
        this.materiale = materiale;
        this.modello = modello;
        this.colore = colore;
    }

    public double prezzo() {
		return modello.getCosto() + modello.getQuantita() * materiale.getCosto();
	}

    public Modello getModello() {
        return modello;
    }

    public Materiale getMateriale() {
        return materiale;
    }

    public Colore getColore() {
        return colore;
    }

    @Override
	public String toString() {
		return  modello + " " + colore + " di " + materiale;
	}
}
