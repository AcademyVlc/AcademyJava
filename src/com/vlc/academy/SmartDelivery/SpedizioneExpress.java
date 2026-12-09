package com.vlc.academy.SmartDelivery;

import com.vlc.academy.SmartDelivery.Exceptions.AssicurazioneNonValidaException;

public class SpedizioneExpress extends Spedizione implements Assicurabile {
    public static final double TARIFFA_KG = 4.0;
    public static final double SUPPLEMENTO = 5.0;
    public static final double PESO_MAX = 15.0;

    private final Assicurazione assicurazione = new Assicurazione();

    public SpedizioneExpress(Cliente customer, String destinationAddress, double weight) {
        super(customer, destinationAddress, weight, PESO_MAX);
    }

    @Override
    public String nomeTipologia() {
        return "Express";
    }

    @Override
    public double calcolaCosto() {
        return TARIFFA_KG * getWeight() + SUPPLEMENTO + calcolaCostoAssicurazione();
    }

    @Override
    public void attivaAssicurazione(double valoreDichiarato) throws AssicurazioneNonValidaException {
        assicurazione.attiva(valoreDichiarato, getStato());
    }

    @Override
    public double calcolaCostoAssicurazione() {
        return assicurazione.costo();
    }

    @Override
    public boolean isAssicurata() {
        return assicurazione.isAttiva();
    }
}
