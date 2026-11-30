package com.vlc.academy.esercizio1;

import java.util.ArrayList;
import java.util.List;

public class Orari {
    private List<Percorso> routes=new ArrayList<>();

    public Percorso creaPercorso(String codice, String categoria){
        Percorso p=new Percorso(codice,categoria);
        routes.add(p);
        return p;
    }

    public List<Percorso> getPercorsi() {
        return routes;
    }

    Percorso getPercorso(String codice){
        for(Percorso p:routes){
            if(p.getCodice().equals(codice)){
                return p;
            }
        }
        System.out.println("Route Not Found<");
        return null;
    }


}
