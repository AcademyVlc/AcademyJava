package com.vlc.academy.SmartDelivery;

import com.vlc.academy.SmartDelivery.Exceptions.AssicurazioneNonValidaException;
import com.vlc.academy.SmartDelivery.Exceptions.SpedizioneDuplicataException;
import com.vlc.academy.SmartDelivery.Exceptions.SpedizioneNonTrovataException;
import com.vlc.academy.SmartDelivery.Exceptions.WrongInputException;

import java.util.ArrayList;
import java.util.List;

public class SpedizioneService {
    private static final double PESO_DEFAULT = 1.0;

    private final SmartDelivery smartDelivery;
    private final List<Spedizione> deliveries = new ArrayList<>();

    public SpedizioneService(SmartDelivery smartDelivery) {
        if (smartDelivery == null) {
            throw new WrongInputException("SmartDelivery nullo");
        }
        this.smartDelivery = smartDelivery;
    }

    public Spedizione creaSpedizione(Cliente customer, String destinationAddress, double weight) {
        verificaClienteRegistrato(customer);
        return registra(new SpedizioneStandard(customer, destinationAddress, weight));
    }

    public Spedizione creaSpedizione(Cliente customer, String destinationAddress) {
        return creaSpedizione(customer, destinationAddress, PESO_DEFAULT);
    }

    public Spedizione creaSpedizioneExpress(Cliente customer, String destinationAddress, double weight) {
        verificaClienteRegistrato(customer);
        return registra(new SpedizioneExpress(customer, destinationAddress, weight));
    }

    public Spedizione creaSpedizioneExpress(Cliente customer, String destinationAddress) {
        return creaSpedizioneExpress(customer, destinationAddress, PESO_DEFAULT);
    }

    public Spedizione creaSpedizioneInternazionale(Cliente customer, String destinationAddress, double weight) {
        verificaClienteRegistrato(customer);
        return registra(new SpedizioneInternazionale(customer, destinationAddress, weight));
    }

    public Spedizione creaSpedizioneInternazionale(Cliente customer, String destinationAddress) {
        return creaSpedizioneInternazionale(customer, destinationAddress, PESO_DEFAULT);
    }

    private void verificaClienteRegistrato(Cliente customer) {
        if (customer == null || smartDelivery.cercaCliente(customer.getId()) == null) {
            throw new WrongInputException("Il cliente non è registrato");
        }
    }


    public Spedizione registra(Spedizione spedizione) {
        if (spedizione == null) {
            throw new WrongInputException("Spedizione nulla");
        }
        boolean esiste = deliveries
                .stream()
                .anyMatch(s -> s.getTrackingID().equals(spedizione.getTrackingID()));
        if (esiste) {
            throw new SpedizioneDuplicataException(
                    "Esiste gia' una spedizione con codice " + spedizione.getTrackingID());
        }

        deliveries.add(spedizione);
        return spedizione;
    }

    public Spedizione cercaSpedizione(String trackingID) throws SpedizioneNonTrovataException {
        return deliveries.stream()
                .filter(s -> s.getTrackingID().equals(trackingID))
                .findFirst()
                .orElseThrow(() -> new SpedizioneNonTrovataException("Spedizione " + trackingID + " non trovata"));
    }

    public List<Spedizione> getTutteLeSpedizioni() {
        return List.copyOf(deliveries);
    }

    public List<Spedizione> getSpedizioniCliente(Cliente customer) {
        return deliveries.stream()
                .filter(s -> s.getCustomer().getId().equals(customer.getId()))
                .toList();
    }

    public double calcolaCosto(Spedizione spedizione) {
        return spedizione.calcolaCosto();
    }

    public double calcolaCostoTotale() {
        return deliveries
                .stream()
                .mapToDouble(Spedizione::calcolaCosto)
                .sum();
    }

    public void cambiaStato(String trackingID, StatoSpedizione nuovoStato) throws SpedizioneNonTrovataException {
        cercaSpedizione(trackingID).cambiaStato(nuovoStato);
    }

    public void attivaAssicurazione(String trackingID, double valoreDichiarato)
            throws SpedizioneNonTrovataException, AssicurazioneNonValidaException {
        Spedizione s = cercaSpedizione(trackingID);
        if (s instanceof Assicurabile assicurabile) {
            assicurabile.attivaAssicurazione(valoreDichiarato);
        } else {
            throw new AssicurazioneNonValidaException(
                    "Questo tipo di spedizione non può essere assicurata");
        }
    }
}
