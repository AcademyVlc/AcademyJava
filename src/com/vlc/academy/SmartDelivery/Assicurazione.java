package com.vlc.academy.SmartDelivery;

import com.vlc.academy.SmartDelivery.Exceptions.AssicurazioneNonValidaException;


final class Assicurazione {
    private boolean attiva;
    private double valoreDichiarato;


    void attiva(double valore, StatoSpedizione statoSpedizione) throws AssicurazioneNonValidaException {

        if (attiva) {
            throw new AssicurazioneNonValidaException("L'assicurazione è già attiva su questa spedizione");
        }

        if (!Double.isFinite(valore) || valore <= 0) {
            throw new AssicurazioneNonValidaException("Il valore dichiarato non e' valido");
        }

        if (statoSpedizione != StatoSpedizione.CREATA && statoSpedizione != StatoSpedizione.IN_PREPARAZIONE) {
            throw new AssicurazioneNonValidaException(
                    "Impossibile attivare l'assicurazione su una spedizione " + statoSpedizione);
        }
        this.valoreDichiarato = valore;
        this.attiva = true;
    }

    double costo() {
        if (attiva) return valoreDichiarato * Assicurabile.PERCENTUALE_ASSICURAZIONE;
        return 0.0;
    }

    boolean isAttiva() {
        return attiva;
    }
}