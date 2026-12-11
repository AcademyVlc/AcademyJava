package com.vlc.academy.Cinema.src.Exceptions;

public class ClosedCinemaException extends Exception {

    public ClosedCinemaException(String message) {
        super(message);
    }

    public ClosedCinemaException() {
        super("The Cinema is closed!");
    }
}
