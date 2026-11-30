package com.vlc.academy.esercizio1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Orari {
    private List<Percorso> routes=new ArrayList<>();
    private List<Treno> trains=new ArrayList<>();

    public Percorso creaPercorso(String codice, String categoria){
        Percorso p=new Percorso(codice,categoria);
        routes.add(p);
        return p;
    }

    public List<Percorso> getPercorsi() {
        return routes;
    }

    public Percorso getPercorso(String codice){
        for(Percorso p:routes){
            if(p.getCodice().equals(codice)){
                return p;
            }
        }
        System.out.println("Route Not Found");
        return null;
    }


    //Fatto in fretta, da controllare
    public Treno nuovoTreno(String codicePercorso, int giorno, int mese, int anno){

        Treno t=new Treno(codicePercorso,giorno,mese,anno);
        Percorso p=getPercorso(codicePercorso);
        if (p==null){
            PercorsoNonValido e=new PercorsoNonValido(codicePercorso);
            System.out.println(e);
            return null;
        }
        trains.add(t);
        return t;


    }

    public List<Treno> getTreni(){

        List<Treno> tmp= new ArrayList<>();
        trains
                .stream()
                .sorted(Comparator.comparingInt(Treno::getAnno)
                        .thenComparingInt((Treno::getMese))
                        .thenComparingInt((Treno::getGiorno)))
                .forEach(tmp::add);
        return tmp;

    }




}
