package com.vlc.academy.esercizio1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Percorso {
    private final String codice;
    private final String categoria;
    private boolean straordinario;
    private final List<Fermata> stops= new ArrayList<>();
    private final List<Treno> trains= new ArrayList<>();

    public Percorso(String codice, String categoria) {
        this.codice = codice;
        this.categoria = categoria;
        this.straordinario = false;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getCodice() {
        return codice;
    }

    public boolean isStraordinario() {
        return straordinario;
    }

    public void setStraordinario(boolean straordinario) {
        this.straordinario = straordinario;
    }

    public Fermata aggiungiFermata(String stazione,int ora, int minuti){

        if (stazione==null) throw new StazioneNonValida("Una stazione non può essere null");
        if (stazione.isEmpty()) throw new StazioneNonValida("Una stazione non può essere vuota");
        if (ora<1 || ora>23) throw new PercorsoNonValido("Ora inserita non valida");
        if (minuti<0 || minuti>59) throw new PercorsoNonValido("Minuti inseriti non validi");

        Fermata f= new Fermata(stazione,ora,minuti);
        stops.add(f);
        return f;
    }

    public List<Fermata> getFermate(){
        List<Fermata> tmp= new ArrayList<>();
                stops
                .stream()
                .sorted(Comparator.comparingInt(Fermata::getOra)
                        .thenComparingInt((Fermata::getMinuti)))
                .forEach(tmp::add);
        return tmp;
    }

    double ritardoMedio(){
        double tot=0.0;
        tot=trains
                .stream()
                .mapToInt(Treno::ritardoFinale)
                .average().orElse(0.0);
        return tot;
    }

    //TODO:BUG DEVE TORNARE IL RITARDO TOTALE, NON LA SOMMA DEI RITARDI
    double ritardoFinale(){
        double tot=0.0;
        tot=trains
                .stream()
                .mapToInt(Treno::ritardoFinale)
                .sum();
        return tot;
    }

    public void aggiungiTreno(Treno t) {
        trains.add(t);
    }

    @Override
    public String toString() {
        return "Percorso: " + codice;
    }
}
