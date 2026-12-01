package com.vlc.academy.esercizio1;

public class Passaggio {
    private final Fermata fermata;
    private final int ora;
    private final int minuti;

    public Passaggio(Fermata fermata, int ora, int minuti) {
        this.fermata = fermata;
        this.ora = ora;
        this.minuti = minuti;
    }

    //manca caso in cui il ritardo inserito non è valido(?)
    public int ritardo(){
      int previsto= fermata.getOra()*60 + fermata.getMinuti();
      int effettivo= this.ora *60 + this.minuti;
      return effettivo - previsto;
    }
}
