package com.vlc.academy.esercizio1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Percorso {
    private final String codice;
    private final String categoria;
    private boolean straordinario;
    private final List<Fermata> stops=new ArrayList<Fermata>();
    private final List<Treno> trains=new ArrayList<Treno>();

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


}
