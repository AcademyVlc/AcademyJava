package com.vlc.academy.esercizio1;

public class Fermata {
    private String stazione;
    private int ora;
    private int minuti;

    public Fermata(String stazione, int ora, int minuti) {
        this.stazione = stazione;
        this.ora = ora;
        this.minuti = minuti;
    }

    public String getStazione() {
        return stazione;
    }

    public void setStazione(String stazione) {
        this.stazione = stazione;
    }

    public int getOra() {
        return ora;
    }

    public void setOra(int ora) {
        this.ora = ora;
    }

    public int getMinuti() {
        return minuti;
    }

    public void setMinuti(int minuti) {
        this.minuti = minuti;
    }

    @Override
    public String toString() {
        return "Fermata " + stazione + " Orario previsto:" + ora + " " + minuti;
    }
}
