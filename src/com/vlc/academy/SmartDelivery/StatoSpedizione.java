package com.vlc.academy.SmartDelivery;

public enum StatoSpedizione {
    CREATA,
    IN_PREPARAZIONE,
    IN_TRANSITO,
    CONSEGNATA,
    ANNULLATA;

    public boolean puoPassareA(StatoSpedizione prossimo) {
        return switch (this) {
            case CREATA -> prossimo == IN_PREPARAZIONE || prossimo == ANNULLATA;
            case IN_PREPARAZIONE -> prossimo == IN_TRANSITO || prossimo == ANNULLATA;
            case IN_TRANSITO -> prossimo == CONSEGNATA;
            case CONSEGNATA, ANNULLATA -> false;
        };
    }
}