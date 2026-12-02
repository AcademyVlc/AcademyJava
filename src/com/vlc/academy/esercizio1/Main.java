package com.vlc.academy.esercizio1;

public class Main{
    public static void main(String[] args) {
        Orari orari = new Orari();
        // R1 - PERCORSI
        System.out.println("R1-PERCORSI");

        //check creaPercorso

        Percorso p1;
        Percorso p2;
        Percorso p3;

        //Input validi
        try {
            p1 = orari.creaPercorso("IC2345", "Intercity");
            p2 = orari.creaPercorso("FR1000", "Frecciarossa");
            p3 = orari.creaPercorso("RV5678", "Regionale");
        } catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
            throw new RuntimeException(e);
        }

        //input non validi
        try {
            p1 = orari.creaPercorso(null, "Intercity");
            p2 = orari.creaPercorso("FR1000", null);
            p3 = orari.creaPercorso("", "");
        } catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        //test ricerca corretta
        try {
            System.out.println("Percorsi: " + orari.getPercorsi());
            System.out.println("Ricerca IC2345: " + orari.getPercorso("IC2345"));

        }
        catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        //test ricerca inesistente
        try{
        System.out.println("Ricerca inesistente di: sdfuoghsodf");
        System.out.println( orari.getPercorso("sdfuoghsodf"));}
        catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        //check straordinario, sto trasformando p1 in straordinario
        System.out.println(p1 + " Straordinario:" + p1.isStraordinario());
        p1.setStraordinario(true);
        System.out.println(p1 + " Straordinario modificato:" + p1.isStraordinario());


        // R2 - FERMATE
        System.out.println("R2-FERMATE");

        Fermata f1;
        Fermata f2;
        Fermata f3;
        Fermata f4;
        Fermata f5;
        Fermata f6=null;

        //inserimento valido
        try{
       //     f6=p1.aggiungiFermata("Test", 25, 30);
         f1 = p1.aggiungiFermata("Torino", 8, 30);
         f2 = p1.aggiungiFermata("Milano", 10, 15);
         f3 = p1.aggiungiFermata("Bologna", 12, 45);
         f4 = p1.aggiungiFermata("Firenze", 15, 0);
         f5 = p1.aggiungiFermata("Roma", 18, 30);

        // Inserimento fuori ordine
        p1.aggiungiFermata("Genova", 7, 45);
        p1.aggiungiFermata("Parma", 11, 0);

        //test ordine getFermate e ToString di fermata
        System.out.println("Fermate ordinate: " + p1.getFermate());
        System.out.println("ToString fermata: " + f1);

        p2.aggiungiFermata("Torino", 9, 0);
        p2.aggiungiFermata("Milano", 10, 0);
        p2.aggiungiFermata("Roma", 13, 30);

        p3.aggiungiFermata("Torino", 6, 0);
        p3.aggiungiFermata("Asti", 7, 15);}
        catch (PercorsoNonValido | StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
            throw new RuntimeException(e);
        }

        // Test eccezioni

        try {
            p1.aggiungiFermata(null, 9, 0);
        } catch (StazioneNonValida | PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            p1.aggiungiFermata("", 9, 0);
        } catch (StazioneNonValida | PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            p1.aggiungiFermata("Test", -1, 30);
        } catch (PercorsoNonValido | StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            p1.aggiungiFermata("Test", 25, 30);
        } catch (PercorsoNonValido | StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            p1.aggiungiFermata("Test", 10, -5);
        } catch (PercorsoNonValido | StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            p1.aggiungiFermata("Test", 10, 75);
        } catch (PercorsoNonValido | StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        // R3 - TRENI
        System.out.println("R3-TRENI");

        Treno t1;
        Treno t2;
        Treno t3;
        Treno t4 = new Treno();

        //test nuovoTreno
        try {
            t1 = orari.nuovoTreno("IC2345", 10, 5, 2025);
            t2 = orari.nuovoTreno("IC2345", 15, 5, 2025);
            t3 = orari.nuovoTreno("FR1000", 20, 6, 2025);
            t4 = orari.nuovoTreno("RV5678", 1, 1, 2024);
        } catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
            throw new RuntimeException(e);
        }

        //stampe treno per check
        System.out.println("Treni: " + orari.getTreni());
        System.out.println("ToString treno: " + t1);
        System.out.println("Percorso di t1: " + t1.getPercorso());
        System.out.println("Data di t1: " +
                t1.getGiorno() + "/" +
                t1.getMese() + "/" +
                t1.getAnno());

        try {
            orari.nuovoTreno("earihgdiusf", 10, 5, 2025);
        } catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            orari.nuovoTreno("IC2345", 32, 5, 2025);
        } catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            orari.nuovoTreno("IC2345", 10, 13, 2025);
        } catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            orari.nuovoTreno("IC2345", 31, 2, 2025);
        } catch (PercorsoNonValido e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        // R4 - PASSAGGI
        System.out.println("R4-PASSAGGI");

        //Dovrebbe tornare false perchè non ho registrato nessun passaggio
        System.out.println("T1 arrivato: " + t1.arrivato());

        //pa3 dovrebbe essere in anticipo(previsto per le 12 e 45) e tornare un negativo
        try {
            Passaggio pa1 = t1.registraPassaggio(f1, 8, 35);
            Passaggio pa2 = t1.registraPassaggio(f2, 10, 45);
            Passaggio pa3 = t1.registraPassaggio(f3, 12, 40);
            Passaggio pa4 = t1.registraPassaggio(f4, 15, 0);
            Passaggio pa5 = t1.registraPassaggio(f5, 19, 0);

            System.out.println("Ritardo pa1: " + pa1.ritardo());
            System.out.println("Ritardo pa2: " + pa2.ritardo());
            System.out.println("Ritardo pa3: " + pa3.ritardo());
            System.out.println("Ritardo pa4: " + pa4.ritardo());
            System.out.println("Ritardo pa5: " + pa5.ritardo());

        } catch (StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
            throw new RuntimeException(e);
        }

        //check se ora è arrivato dopo aver registrato
        System.out.println("T1 arrivato: " + t1.arrivato());

        // Fermata appartenente a un altro percorso
        try {
            if(!p2.getFermate().isEmpty()) {
                t1.registraPassaggio(p2.getFermate().getFirst(), 9, 10);
            }
        } catch (StazioneNonValida e) {
            System.out.println("Fermata appartente ad un altro percorso");
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        // Fermata null

        try {
            t1.registraPassaggio(null, 10, 0);
        } catch (StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        // Orari effettivi anomali

        try {
            t1.registraPassaggio(f1, -1, 30);
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        try {
            t1.registraPassaggio(f1, 10, 80);
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        // R5 - STATISTICHE TRENO
        System.out.println("R5-STATISTICHE TRENO");


        try {
            t2.registraPassaggio(f1, 8, 35);
            t2.registraPassaggio(f2, 10, 45);
        } catch (StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
            throw new RuntimeException(e);
        }

        //test ritardi
        System.out.println("Ritardo massimo t1: " + t1.ritardoMassimo());
        System.out.println("Ritardo finale t1: " + t1.ritardoFinale());

        System.out.println("Ritardo massimo t2: " + t2.ritardoMassimo());
        System.out.println("Ritardo finale t2: " + t2.ritardoFinale());

        //questi dovrebbero essere 0 perchè senza passaggi
        System.out.println("Ritardo massimo t3 senza passaggi: " +
                t3.ritardoMassimo());

        System.out.println("Ritardo finale t3 senza passaggi: " +
                t3.ritardoFinale());

        // R5 - STATISTICHE PERCORSO

        System.out.println("Ritardo medio p1: " + p1.ritardoMedio());
        System.out.println("Ritardo finale p1: " + p1.ritardoFinale());

        System.out.println("Ritardo medio p2: " + p2.ritardoMedio());
        System.out.println("Ritardo finale p2: " + p2.ritardoFinale());

        System.out.println("Ritardo medio p3: " + p3.ritardoMedio());
        System.out.println("Ritardo finale p3: " + p3.ritardoFinale());

        // Anticipo

        try { if(!p2.getFermate().isEmpty()){
            Passaggio pa6 = t3.registraPassaggio(
                    p2.getFermate().get(0), 8, 50);

            Passaggio pa7 = t3.registraPassaggio(
                    p2.getFermate().get(1), 10, 0);

            System.out.println("Passaggio in anticipo: " + pa6.ritardo());
            System.out.println("Passaggio puntuale: " + pa7.ritardo());}

        } catch (StazioneNonValida e) {
            System.out.println(e.getClass().getSimpleName() +":"+ e.getMessage());
        }

        System.out.println("Ritardo massimo t3: " + t3.ritardoMassimo());
        System.out.println("Ritardo finale t3: " + t3.ritardoFinale());

        System.out.println("Ritardo medio p2 aggiornato: " + p2.ritardoMedio());
        System.out.println("Ritardo finale p2 aggiornato: " + p2.ritardoFinale());


    }
}