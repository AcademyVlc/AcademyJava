package com.vlc.academy.SmartDelivery;

import com.vlc.academy.SmartDelivery.Exceptions.PesoNonValidoException;
import com.vlc.academy.SmartDelivery.Exceptions.StatoNonValidoException;
import com.vlc.academy.SmartDelivery.Exceptions.WrongInputException;

public abstract class Spedizione {
    private static int serial = 1;

    private final String trackingID;
    private final Cliente customer;
    private final String destinationAddress;
    private final double weight;
    private StatoSpedizione stato;

    protected Spedizione(Cliente customer, String destinationAddress, double weight, double pesoMax) {

        if (customer == null || destinationAddress == null || destinationAddress.isBlank()) {
            throw new WrongInputException("Errore inserimento campi Spedizione");
        }
        if (!Double.isFinite(weight) || weight <= 0 || weight > pesoMax) {
            throw new PesoNonValidoException("Peso non valido");
        }

        this.trackingID = "SPDZ" + serial++;
        this.customer = customer;
        this.destinationAddress = destinationAddress;
        this.weight = weight;
        this.stato = StatoSpedizione.CREATA;
    }

    public abstract String nomeTipologia();

    public String getTipologia() {
        return nomeTipologia();
    }

    public String getTrackingID() {
        return trackingID;
    }

    public Cliente getCustomer() {
        return customer;
    }

    public String getDestinationAddress() {
        return destinationAddress;
    }

    public StatoSpedizione getStato() {
        return stato;
    }

    public double getWeight() {
        return weight;
    }

    public void cambiaStato(StatoSpedizione nuovoStato) {
        if (nuovoStato == null || !stato.puoPassareA(nuovoStato)) {
            throw new StatoNonValidoException("Impossibile passare a questo stato");
        }

        this.stato = nuovoStato;
    }

    public abstract double calcolaCosto();

    @Override
    public String toString() {
        return String.format("Spedizione: %s (%s)%nMittente: %s %s%nDestinazione: %s%nPeso: %.1f kg%nStato: %s%nCosto: %.2f EUR",
                trackingID, nomeTipologia(), customer.getName(), customer.getSurname(),
                destinationAddress, weight, stato, calcolaCosto());
    }
}