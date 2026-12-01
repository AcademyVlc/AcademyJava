package com.vlc.academy.esercizio1;

import java.util.*;

public class Orari {
    private Map<String,Percorso> routes =new HashMap<String,Percorso>();
    private List<Treno> trains=new ArrayList<>();

    public Percorso creaPercorso(String codice, String categoria){
        Percorso p=new Percorso(codice,categoria);
        routes.put(codice,p);
        return p;
    }

    public List<Percorso> getPercorsi() {
        return new ArrayList<>(routes.values());
    }

    public Percorso getPercorso(String codice){
        Percorso p=routes.get(codice);
        if(p==null){ throw new PercorsoNonValido("Percorso" + codice +"non trovato"); }
        return p;
        }



    public Treno nuovoTreno(String codicePercorso, int giorno, int mese, int anno){

        Percorso p=getPercorso(codicePercorso);
        if (p==null){
           throw new PercorsoNonValido("Percorso" + codicePercorso + "non trovato");
        }
        Treno t=new Treno(p,giorno,mese,anno);
        trains.add(t);
        p.aggiungiTreno(t);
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
