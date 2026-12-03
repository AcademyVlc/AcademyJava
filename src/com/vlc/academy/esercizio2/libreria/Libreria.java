package com.vlc.academy.esercizio2.libreria;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;


public class Libreria {
    private final List<Editore> editori=new ArrayList<>();
    private final List<Libro> libri=new ArrayList<>();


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

    public List<Editore> getEditori(){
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

    public Libro creaLibro(String titolo, String autore, int anno, double prezzo, String nomeEditore,int quantita)
            throws EditoreInesistente {
        if(titolo==null || autore==null || anno<0 || nomeEditore==null){
            throw new BadInputException("Tempo o stringa non validi");
        }


        Editore e=getEditore(nomeEditore);
        if(e==null){
            throw new EditoreInesistente("Editore " + nomeEditore +" non presente");
        }

        Libro l=new Libro(titolo,autore,anno,prezzo,e,quantita);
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


    public LinkedList<Libro> getClassificaSettimana(final int settimana){

        LinkedList<Libro> tmp=new LinkedList<>(libri);

            tmp
                .sort((l1,l2) ->
                                Integer.compare
                                        (l2.getVenditeSettimana().get(settimana),
                                                l1.getVenditeSettimana().get(settimana)));

        return tmp;
    }

    public LinkedList<Libro> getClassificaMese(final int mese){

        LinkedList<Libro> tmp=new LinkedList<>(libri);

        tmp
                .sort((l1,l2) ->
                        Integer.compare
                                (l2.getVenditeMese().get(mese),
                                        l1.getVenditeMese().get(mese)));

        return tmp;
    }

    public List<Ordine> getOrdini(){
        return libri
                .stream()
                .map(Libro::getOrdini)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public void ordineRicevuto(int numOrdine){
        Ordine o=getFromSerial(numOrdine);
        if(o==null){
            System.out.println("Ordine non presente");
        }
        else{
            o.Ricevuto();
            int numLibriGiaInLibreria=(o.getLibro().getQuantita());
            o.getLibro().setQuantita(numLibriGiaInLibreria + o.getLibro().getQuantita());
        }
    }

    private Ordine getFromSerial(int numOrdine) {
        return  getOrdini()
                .stream()
                .filter(o->o.getNumero()==numOrdine)
                .findFirst().orElse(null);
    }

   public void leggi(String file){

       try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
           String line;
           while ((line = reader.readLine()) != null) {

               String[] campi = line.split(";");

               for (int i=0;i<campi.length;i++) {
                   if(campi[i].equals("E")){
                       creaEditore(campi[i+1],Integer.parseInt(campi[i+2]),campi[i+3]);
                       i=i+3;
                   }
                   else if(campi[i].equals("L")){
                       creaLibro(campi[i+1],campi[i+2],Integer.parseInt(campi[i+3]),Double.parseDouble(campi[i+4]),campi[i+5]);
                       i=i+5;
                   }

               }
           }
       } catch (IOException | EditoreInesistente e) {
           throw new RuntimeException("Errore lettura file");
       }
   }

}

