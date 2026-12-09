package com.vlc.academy.esercizio5.src.restaurantChain;

import java.io.Serial;

public class InvalidName extends Exception {
    @Serial
    private static final long serialVersionUID = 1L;

    public InvalidName(String msg) {
        super (msg);
    }
    public InvalidName() {
        super ();
    }

}
