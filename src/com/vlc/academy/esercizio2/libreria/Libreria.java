package com.vlc.academy.esercizio2.libreria;

import java.util.*;

public class Libreria {
    private final List<Editore> editori=new ArrayList<>();
    private final List<Libro> libri=new ArrayList<>();
    private final List<Ordine> ordini=new ArrayList<>();

    public Editore creaEditore(String nome, int tempoConsegna, String email){
        if(tempoConsegna<0 || nome==null || email==null || nome.isBlank() || email.isBlank()){
            throw new BadInputException("Tempo o stringa non validi");
        }

        Editore e=getEditore(nome);
        if(e!=null){
            System.out.println("Editore" + nome + " già presente");
        }else{
            e=new Editore(nome,tempoConsegna,email);
            editori.add(e);
        }
        return e;
    }

    //ritorna null se non ha match
    public Editore getEditore(String nome){
        return  editori.stream()
                .filter(e->e.getNome().equals(nome))
                .findFirst().orElse(null);
    }

    public List<Editore> getEditoriList(){
        return editori
                .stream()
                .sorted(Comparator.comparing(Editore::getNome))
                .toList();
    }

    public Libro creaLibro(String titolo, String autore, int anno, double prezzo, String nomeEditore)
    			throws EditoreInesistente {
        if(titolo==null || autore==null || anno<0 || nomeEditore==null){
            throw new BadInputException("Tempo o stringa non validi");
        }


        Editore e=getEditore(nomeEditore);
        if(e==null){
            throw new EditoreInesistente("Editore " + nomeEditore +" non presente");
        }

        Libro l=new Libro(titolo,autore,anno,prezzo,e);
        libri.add(l);
        return l;
    }

    //ricerca Libro, se non trova niente torna null
    public Libro getLibro(String autore, String titolo){
    if(titolo==null && autore==null){
        throw new BadInputException("Stringhe non valide");
    }
    Libro l;

    if(autore==null) {l= ricercaLibro(titolo,1);}

    else if(titolo==null){ l= ricercaLibro(autore,2);}

    else{l=ricercaLibro(autore,titolo);}

    if(l==null){System.out.println("Libro non presente");}

    return l;
    }

    private Libro ricercaLibro(String campo,int mode){

        if(mode==1){
            return libri
                    .stream()
                    .filter(e->e.getTitolo().equals(campo))
                    .findFirst().orElse(null);
        }
        if(mode==2){
            return libri
                    .stream()
                    .filter(e->e.getAutore().equals(campo))
                    .findFirst().orElse(null);
        }

        return null;
    }

    private Libro ricercaLibro(String autore, String titolo){

        return libri
                .stream()
                .filter(e->e.getAutore().equals(autore))
                .filter(e->e.getTitolo().equals(titolo))
                .findFirst().orElse(null);

    }

//
//    public List<Libro> getClassificaSettimana(final int settimana){
//
//
//        List<Vendita> vendite=new ArrayList<>();
//        for(Libro l:libri){
//            vendite.addAll(l.getVendite());
//        }
//
//        for(Vendita v:vendite){
//            v.getLibro().
//        }
//
//  //      map=RiordinaMappa(map);
//
//        return map;
//    }

//    private LinkedHashMap<Integer, Long> RiordinaMappa(Map<Integer, Long> map) {
//
//        Map<Integer, Long> map=new LinkedHashMap<>();
//
//        return (LinkedHashMap<Integer, Long>) map.entrySet()
//                .stream()
//                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
//                .forEach();
//
//    }

    public Collection getClassificaMese(final int mese){
        return null;
    }

    public List<Ordine> getOrdini(){
        return ordini;
    }

//    public void ordineRicevuto(int numOrdine){
//        Optional<Ordine> tmp=
//        this.getOrdini()
//                .stream()
//                .filter(o->o.getNumero()==numOrdine)
//                .findFirst().orElse(null);
//
//        if (tmp.isPresent()){
//            tmp.get().getLibro().getQuantita()
//        }
//        else{System.out.println("Ordine non presente");}
//    }

//    public void leggi(String file){
//    }
}
