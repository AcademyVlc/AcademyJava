package com.vlc.academy.esercizio2;

import com.vlc.academy.esercizio2.libreria.*;


public class Esempio {

    public static void main(String[] args) throws EditoreInesistente, VenditaNonValidaException {

        Libreria libreria = new Libreria();

        System.out.println("R1-EDITORI");

        try {
            Editore e1 = libreria.creaEditore(
                    "Mondadori", 5, "info@mondadori.it"
            );

            Editore e2 = libreria.creaEditore(
                    "Feltrinelli", 3, "info@feltrinelli.it"
            );

            Editore e3 = libreria.creaEditore(
                    "Einaudi", 7, "info@einaudi.it"
            );

            System.out.println("Creato: " + e1.getNome());
            System.out.println("Creato: " + e2.getNome());
            System.out.println("Creato: " + e3.getNome());

            System.out.println("Elenco editori:");
            for (Editore e : libreria.getEditori()) {
                System.out.println(e);
            }

            System.out.println("Ricerca Mondadori:");
            System.out.println(libreria.getEditore("Mondadori").getNome());

            System.out.println("Ricerca editore inesistente:");
            System.out.println(libreria.getEditore("Disney"));

        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }

        System.out.println("R2-LIBRI");

        try {
            Libro l1 = libreria.creaLibro(
                    "1984", "George Orwell", 1949, 15.50, "Mondadori"
            );

            Libro l2 = libreria.creaLibro(
                    "Il piccolo principe", "Antoine de Saint-Exupery",
                    1943, 12.00, "Feltrinelli"
            );

            Libro l3 = libreria.creaLibro(
                    "Il nome della rosa", "Umberto Eco",
                    1980, 18.00, "Einaudi"
            );

            Libro l4 = libreria.creaLibro(
                    "La fattoria degli animali", "George Orwell",
                    1945, 13.00, "Mondadori"
            );

            l1.setQuantita(10);
            l2.setQuantita(5);
            l3.setQuantita(8);
            l4.setQuantita(15);

            System.out.println("Libri creati:");
            System.out.println(l1.getTitolo() + " - " + l1.getAutore());
            System.out.println(l2.getTitolo() + " - " + l2.getAutore());
            System.out.println(l3.getTitolo() + " - " + l3.getAutore());
            System.out.println(l4.getTitolo() + " - " + l4.getAutore());

            System.out.println("Ricerca per titolo:");
            Libro trovato = libreria.getLibro(null, "1984");
            System.out.println(trovato.getTitolo());

            System.out.println("Ricerca per autore:");
            trovato = libreria.getLibro("George Orwell", null);
            System.out.println(trovato.getTitolo());

            System.out.println("Ricerca per autore e titolo:");
            trovato = libreria.getLibro("Umberto Eco", "Il nome della rosa");
            System.out.println(trovato.getTitolo());

            System.out.println("Ricerca libro inesistente:");
            System.out.println(libreria.getLibro(null, "Harry Potter"));

            System.out.println("Provo a creare un libro con editore inesistente:");
            libreria.creaLibro(
                    "Libro Fantasma", "Autore", 2020, 10.0, "Disney"
            );

        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }

        System.out.println("R3-VENDITE");

        Libro libro1984 = libreria.getLibro("George Orwell", "1984");
        Libro libroPrincipe = libreria.getLibro(
                "Antoine de Saint-Exupery", "Il piccolo principe"
        );

        try {
            System.out.println("Quantità iniziale 1984: " + libro1984.getQuantita());

            libro1984.registraVendita(10, 3);
            libro1984.registraVendita(10, 3);
            libro1984.registraVendita(10, 3);

            libroPrincipe.registraVendita(10, 3);
            libroPrincipe.registraVendita(10, 3);

            System.out.println("Quantità finale 1984: " + libro1984.getQuantita());

            System.out.println("Classifica settimana 10:");
            for (Libro l : libreria.getClassificaSettimana(10)) {
                System.out.println(l.getTitolo());
            }

            System.out.println("Classifica mese 3:");
            for (Libro l : libreria.getClassificaMese(3)) {
                System.out.println(l.getTitolo());
            }

            System.out.println("Provo vendita con settimana 0:");
            libro1984.registraVendita(0, 3);

            System.out.println("Provo vendita con settimana 53:");
            libro1984.registraVendita(53, 3);

            System.out.println("Provo vendita con mese 13:");
            libro1984.registraVendita(10, 13);

            System.out.println("Provo classifica con settimana 0:");
            libreria.getClassificaSettimana(0);

            System.out.println("Provo classifica con mese 13:");
            libreria.getClassificaMese(13);

        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }

        System.out.println("R4-ORDINI");

        try {
            libro1984.setQuantita(6);
            libro1984.setParametri(5, 20);

            System.out.println("Quantità iniziale: " + libro1984.getQuantita());

            System.out.println("Vendo una copia...");
            libro1984.registraVendita(20, 6);

            System.out.println("Quantità dopo la vendita: " + libro1984.getQuantita());

            System.out.println("Ordini generati:");

            for (Ordine o : libreria.getOrdini()) {
                System.out.println(
                        "Ordine numero: " + o.getNumero()
                );
                System.out.println(
                        "Libro: " + o.getLibro().getTitolo()
                );
                System.out.println(
                        "Editore: " + o.getEditore().getNome()
                );
                System.out.println(
                        "Quantità ordinata: " + o.getQuantita()
                );
                System.out.println(
                        "Consegnato: " + o.isConsegnato()
                );
                System.out.println("----------------------");
            }

            if (!libreria.getOrdini().isEmpty()) {

                Ordine ordine = libreria.getOrdini().getFirst();

                System.out.println("Ricezione ordine " + ordine.getNumero());

                libreria.ordineRicevuto(ordine.getNumero());

                System.out.println("Ordine consegnato: " + ordine.isConsegnato());

                System.out.println("Nuova quantità del libro: " + libro1984.getQuantita());

                System.out.println("Provo a ricevere nuovamente lo stesso ordine:");
                libreria.ordineRicevuto(ordine.getNumero());
            }

            System.out.println("Provo a ricevere ordine inesistente:");
            libreria.ordineRicevuto(-100);

        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }

        System.out.println("R5-LETTURA FILE");

        try {
            System.out.println("Lettura file dati.txt...");
            libreria.leggi("C:\\Users\\Sebastiano\\IdeaProjects\\AcademyJava\\src\\com\\vlc\\academy\\esercizio2\\libreria\\dati.txt");

            System.out.println("Lettura completata.");

            System.out.println("Editori caricati:");
            for (Editore e : libreria.getEditori()) {
                System.out.println(e.getNome());
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Provo a leggere un file inesistente:");
            libreria.leggi("inesistente.txt");

        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }

        try {
            System.out.println("Provo a leggere un percorso null:");
            libreria.leggi(null);

        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName() + " " + e.getMessage());
        }
    }

    }


