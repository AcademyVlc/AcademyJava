package com.vlc.academy.esercizio1;

public class Treno {
    private Percorso percorso;
    private int giorno;
    private final int mese;
    private final int anno;

    public Treno(Percorso p, int giorno, int mese, int anno) {
        this.percorso = p;
        this.giorno = giorno;
        this.mese = mese;
        this.anno = anno;
    }

    public Percorso getPercorso() {return percorso;}

    public int getGiorno() {
        return giorno;
    }

    public int getMese() {
        return mese;
    }

    public int getAnno() {
        return anno;
    }

    @Override
    public String toString() {
        return String.format("Treno che percorre" + percorso.getCodice() + " di data: " + this.getGiorno() + "/" + this.getMese() + "/" + this.getAnno());
    }
}
