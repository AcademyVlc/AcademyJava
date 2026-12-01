package com.vlc.academy.esercizio1;

public class Fermata {
    private final String stazione;
    private final int ora;
    private final int minuti;

    public Fermata(String stazione, int ora, int minuti) {
        this.stazione = stazione;
        this.ora = ora;
        this.minuti = minuti;
    }

    public String getStazione() {
        return stazione;
    }

    public int getOra() {
        return ora;
    }

    public int getMinuti() {
        return minuti;
    }

    @Override
    public String toString() {
        return "Fermata " + stazione + " con orario previsto:" + ora + ":" + minuti;
    }
}
