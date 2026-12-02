package com.vlc.academy.esercizio1;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.*;

public class Orari {
    private final Map<String,Percorso> routes = new HashMap<>();
    private final List<Treno> trains=new ArrayList<>();

    public Percorso creaPercorso(String codice, String categoria) throws PercorsoNonValido {
        if(codice==null||categoria==null){
            throw new PercorsoNonValido("Codice o categoria null");
        }
        if(codice.isEmpty() || categoria.isEmpty()){
            throw new PercorsoNonValido("Codice o categoria vuoti");
        }

        Percorso p=new Percorso(codice,categoria);
        aggiungiPercorso(codice,p);
        return p;
    }

    public void aggiungiPercorso(String codice, Percorso p) {
        routes.put(codice, p);
    }

    public List<Percorso> getPercorsi() {
        return new ArrayList<>(routes.values());
    }

    public Percorso getPercorso(String codice) throws PercorsoNonValido {
        Percorso p=routes.get(codice);
        if(p==null){ throw new PercorsoNonValido("Percorso " + codice +"non trovato"); }
        return p;
        }


    public Treno nuovoTreno(String codicePercorso, int giorno, int mese, int anno) throws PercorsoNonValido {

        try {
          LocalDate.of(anno, mese, giorno);
        } catch (DateTimeException e) {
            throw new PercorsoNonValido("Data illegale");
        }


        Percorso p=getPercorso(codicePercorso);
        if (p==null){
           throw new PercorsoNonValido("Percorso" + codicePercorso + "non trovato ");
        }
        Treno t=new Treno(p,giorno,mese,anno);
        trains.add(t);
        p.aggiungiTreno(t);
        return t;


    }

    public List<Treno> getTreni(){

//        List<Treno> tmp= new ArrayList<>();
        return trains
                .stream()
                .sorted(Comparator.comparingInt(Treno::getAnno)
                        .thenComparingInt((Treno::getMese))
                        .thenComparingInt((Treno::getGiorno))
                        .reversed()).toList();
//                .forEach(tmp::add);
//        return tmp;

    }




}
