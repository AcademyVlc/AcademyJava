package com.vlc.academy.esercizio3.abbigliamento;

import static com.vlc.academy.esercizio3.abbigliamento.Abbigliamento.stampaCapi;
import static com.vlc.academy.esercizio3.abbigliamento.Abbigliamento.stampaCollezioni;

public class Main {

    public static void main(String[] args) {

        System.out.println("R1-MODELLI");

        Modello tshirt = new Modello("t-shirt", 5.0, 1.5);
        Modello pantalone = new Modello("pantalone", 12.0, 2.0);
        Modello felpa = new Modello("felpa", 15.0, 2.5);

        System.out.println(tshirt.getNome());
        System.out.println(tshirt.getCosto());
        System.out.println(tshirt.getQuantita());

        System.out.println("R2-MATERIALI E COLORI");

        Materiale cotone = new Materiale("cotone", 4.0);
        Materiale lana = new Materiale("lana", 8.0);
        Materiale poliestere = new Materiale("poliestere", 2.5);

        Colore rosa = new Colore("rosa");
        Colore nero = new Colore("nero");
        Colore bianco = new Colore("bianco");

        System.out.println(cotone.getNome() + " " + cotone.getCosto());
        System.out.println(lana.getNome() + " " + lana.getCosto());
        System.out.println(rosa.getNome());

        System.out.println("R3-CAPI");

        Capo capo1 = new Capo(cotone, tshirt, rosa);
        Capo capo2 = new Capo(lana, pantalone, nero);
        Capo capo3 = new Capo(poliestere, felpa, bianco);

        System.out.println(capo1);
        System.out.println(capo2);
        System.out.println(capo3);

        System.out.println("Prezzo t-shirt: " + capo1.prezzo());
        System.out.println("Prezzo pantalone: " + capo2.prezzo());
        System.out.println("Prezzo felpa: " + capo3.prezzo());

        System.out.println("R4-COLLEZIONE");

        Collezione collezione = new Collezione();

        collezione.add(capo1);
        collezione.add(capo2);
        collezione.add(capo3);

        System.out.println("Ricerca per modello t-shirt:");
        stampaCapi(collezione.trova(tshirt));

        System.out.println("Ricerca per colore nero:");
        stampaCapi(collezione.trova(nero));

        System.out.println("Ricerca per materiale cotone:");
        stampaCapi(collezione.trova(cotone));

        System.out.println("R5-LETTURA FILE");

        Abbigliamento abbigliamento = new Abbigliamento();

        try {

            abbigliamento.leggiFile("C:\\Users\\Sebastiano\\IdeaProjects\\AcademyJava\\src\\com\\vlc\\academy\\esercizio3\\abbigliamento\\Test.txt");

            System.out.println("Ricerca modello:");
            System.out.println(abbigliamento.getModello("t-shirt"));

            System.out.println("Ricerca colore:");
            System.out.println(abbigliamento.getColore("rosa"));

            System.out.println("Ricerca materiale:");
            System.out.println(abbigliamento.getMateriale("cotone"));

            System.out.println("Ricerca capo:");
            System.out.println(abbigliamento.getCapo("capo1"));

            System.out.println("Ricerca collezione:");
            stampaCollezioni(abbigliamento.getCollezione("estate"));

        } catch (Exception e) {
            System.out.println("Errore durante la lettura: " + e.getMessage());
        }

        System.out.println("TEST ELEMENTI INESISTENTI");

        System.out.println("Modello inesistente: "
                + abbigliamento.getModello("inesistente"));

        System.out.println("Colore inesistente: "
                + abbigliamento.getColore("viola"));

        System.out.println("Materiale inesistente: "
                + abbigliamento.getMateriale("seta"));

        System.out.println("Capo inesistente: "
                + abbigliamento.getCapo("capo999"));

        System.out.println("Collezione inesistente: "
                + abbigliamento.getCollezione("inverno"));
    }


}