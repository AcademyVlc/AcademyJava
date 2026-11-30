package com.vlc.academy.esercizio1;

public class Treno {
    private String codicePercorso;
    int giorno;
    int mese;
    int anno;

    public Treno(String codicePercorso, int giorno, int mese, int anno) {
        this.codicePercorso = codicePercorso;
        this.giorno = giorno;
        this.mese = mese;
        this.anno = anno;
    }

    //TODO
    public Percorso getPercorso() {
        return ;
    }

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
        return "Treno " + ;
    }
}
