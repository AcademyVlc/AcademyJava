package com.vlc.academy.esercizio1;

import java.util.ArrayList;
import java.util.List;

public class Treno {
    private Percorso percorso;
    private int giorno;
    private int mese;
    private int anno;
    private final List<Passaggio> passaggi= new ArrayList<>();

    public Treno(){}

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

    public Passaggio registraPassaggio(Fermata fermata, int ora, int minuti) throws StazioneNonValida {
        if(fermata==null) throw new StazioneNonValida("Fermata null");
        if (ora<1 || ora>23) throw new StazioneNonValida("Ora inserita non valida");
        if (minuti<0 || minuti>59) throw new StazioneNonValida("Minuti inseriti non validi");

        if(percorso != null && percorso.getFermate().contains(fermata)){
            Passaggio p=new Passaggio(fermata,ora,minuti);
            this.passaggi.add(p);
            return p;
        }
        else{ throw  new StazioneNonValida("Stazione " + fermata.getStazione() + " non valida");
        }

    }

    public boolean arrivato(){
        return !passaggi.isEmpty();
    }

    public int ritardoMassimo (){
        int max;
        max=passaggi
                .stream()
                .mapToInt(Passaggio::ritardo)
                .max().orElse(0);
        return max;
    }

    public int ritardoFinale (){
        int tot;
        tot=passaggi
                .stream()
                .mapToInt(Passaggio::ritardo)
                .sum();
        return tot;
    }

    @Override
    public String toString() {
        if(percorso == null) return "";
        return String.format("Treno che fa la tratta " + percorso.getCodice() + " di data: " + this.getGiorno() + "/" + this.getMese() + "/" + this.getAnno());
    }
}
