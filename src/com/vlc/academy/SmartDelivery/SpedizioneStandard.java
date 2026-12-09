package com.vlc.academy.SmartDelivery;


public class SpedizioneStandard extends Spedizione {
    public static final double TARIFFA_KG = 2.50;
    public static final double SUPPLEMENTO = 0.0;
    public static final double PESO_MAX = 30.0;

    public SpedizioneStandard(Cliente customer, String destinationAddress, double weight) {

        super(customer, destinationAddress, weight,PESO_MAX);

    }

    @Override
    public double calcolaCosto() {
        return TARIFFA_KG * getWeight() + SUPPLEMENTO;
    }

    @Override
    public String nomeTipologia() {
        return "Standard";
    }
}


