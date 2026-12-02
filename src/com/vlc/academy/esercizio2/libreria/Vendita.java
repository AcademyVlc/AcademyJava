package com.vlc.academy.esercizio2.libreria;

public class Vendita {
    private final int settimana;
    private final int mese;

    public Vendita(int settimana, int mese) {
        this.settimana = settimana;
        this.mese = mese;
    }

    public int getMese() {
        return mese;
    }

    public int getSettimana() {
        return settimana;
    }
}
