package com.vlc.academy.SmartDelivery;

import com.vlc.academy.SmartDelivery.Exceptions.AssicurazioneNonValidaException;

public interface Assicurabile {
    double PERCENTUALE_ASSICURAZIONE = 0.02;;
    void attivaAssicurazione(double valoreDichiarato) throws AssicurazioneNonValidaException;
    double calcolaCostoAssicurazione();
    boolean isAssicurata();
}
