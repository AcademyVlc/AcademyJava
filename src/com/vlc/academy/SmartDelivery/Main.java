package com.vlc.academy.SmartDelivery;

public class Main {

    public static void main(String[] args) {
        SmartDelivery sd = new SmartDelivery();
        SpedizioneService service = new SpedizioneService(sd);
        ReportService report = new ReportService(service);
        Cliente mario = null;
        Cliente giulia = null;

        System.out.println("R1");
        try {
            mario = new Cliente("C001", "Mario", "Rossi", "mariorossi@gmail.com", "Via Roma 1, Torino");
            giulia = new Cliente("C002", "Giulia", "Bianchi", "giuliabianchi@gmail.com", "Via Dante 5, Milano");
            sd.registraCliente(mario);
            sd.registraCliente(giulia);

            Spedizione s1 = service.creaSpedizione(mario, "Torino", 3.0);
            Spedizione s2 = service.creaSpedizione(mario, "Milano");
            Spedizione s3 = service.creaSpedizione(giulia, "Napoli", 5.0);
            System.out.println(s1);
            System.out.println(s2);

            System.out.println("Ricerca per codice:" + service.cercaSpedizione(s3.getTrackingID()));
            System.out.println("Spedizioni di Mario: " + service.getSpedizioniCliente(mario));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("R2");
        SpedizioneService serviceR2 = new SpedizioneService(sd);
        try {
            Spedizione standard = serviceR2.creaSpedizione(mario, "Torino", 3);
            Spedizione express = serviceR2.creaSpedizioneExpress(mario, "Roma", 3);
            Spedizione expressAss = serviceR2.creaSpedizioneExpress(mario, "Firenze", 3);
            Spedizione interAss = serviceR2.creaSpedizioneInternazionale(giulia, "Parigi", 3);

            serviceR2.attivaAssicurazione(expressAss.getTrackingID(), 200);
            serviceR2.attivaAssicurazione(interAss.getTrackingID(), 200);

            System.out.println("Standard 3 kg: " + standard.calcolaCosto());
            System.out.println("Express 3 kg non assicurata: " + express.calcolaCosto());
            System.out.println("Express 3 kg assicurata 200: " + expressAss.calcolaCosto());
            System.out.println("Internazionale 3 kg assicurata 200: " + interAss.calcolaCosto());
            System.out.println("Totale (dovrebbe essere 77.5): " + serviceR2.calcolaCostoTotale());

            serviceR2.attivaAssicurazione(standard.getTrackingID(), 100); // Standard non assicurabile
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("R3");

        try {
            Spedizione s = service.creaSpedizioneExpress(mario, "Bologna", 4);
            System.out.println("Spedizione " + s.getTrackingID() + " creata correttamente.");
            service.attivaAssicurazione(s.getTrackingID(), 300);

            service.cambiaStato(s.getTrackingID(), StatoSpedizione.IN_PREPARAZIONE);
            System.out.println("Spedizione " + s.getTrackingID() + " in preparazione.");
            service.cambiaStato(s.getTrackingID(), StatoSpedizione.IN_TRANSITO);
            System.out.println("Spedizione " + s.getTrackingID() + " in transito.");
            service.cambiaStato(s.getTrackingID(), StatoSpedizione.CONSEGNATA);
            System.out.println("Spedizione " + s.getTrackingID() + " consegnata correttamente.");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Spedizione inesistente
        try {
            service.cercaSpedizione("SPD999");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Duplicato
        try {
            Spedizione s = service.creaSpedizione(giulia, "Genova", 2);
            service.registra(s);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Peso negativo
        try {
            service.creaSpedizione(mario, "Pisa", -3);
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }

        // Peso oltre il limite
        try {
            service.creaSpedizioneExpress(mario, "Roma", 16);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Consegna diretta di una spedizione appena creata
        try {
            Spedizione s = service.creaSpedizione(mario, "Bari", 2);
            service.cambiaStato(s.getTrackingID(), StatoSpedizione.CONSEGNATA);
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }

        // Annullamento di una spedizione in transito
        try {
            Spedizione s = service.creaSpedizioneInternazionale(giulia, "Madrid", 6);
            service.cambiaStato(s.getTrackingID(), StatoSpedizione.IN_PREPARAZIONE);
            service.cambiaStato(s.getTrackingID(), StatoSpedizione.IN_TRANSITO);
            service.cambiaStato(s.getTrackingID(), StatoSpedizione.ANNULLATA);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Assicurazione con valore non valido
        try {
            Spedizione s = service.creaSpedizioneExpress(mario, "Verona", 2);
            service.attivaAssicurazione(s.getTrackingID(), -50);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Assicurazione su spedizione in transito
        try {
            Spedizione s = service.creaSpedizioneExpress(giulia, "Padova", 2);
            service.cambiaStato(s.getTrackingID(), StatoSpedizione.IN_PREPARAZIONE);
            service.cambiaStato(s.getTrackingID(), StatoSpedizione.IN_TRANSITO);
            service.attivaAssicurazione(s.getTrackingID(), 100);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Report
        System.out.println("Report");
        System.out.println("Totale spedizioni: " + report.numeroTotale());
        System.out.println("Per tipologia: " + report.numeroPerTipologia());
        System.out.println("Per stato: " + report.numeroPerStato());
        System.out.println("Ricavi consegnate: " + report.ricaviConsegnate());
        report.piuCostosaNonAnnullata()
                .ifPresent(s -> System.out.println(
                        "Piu' costosa: " + s.getTrackingID() + " (" + s.calcolaCosto() + ")"));
        System.out.println("Assicurate non annullate: " + report.assicurateNonAnnullate().size());
    }
}