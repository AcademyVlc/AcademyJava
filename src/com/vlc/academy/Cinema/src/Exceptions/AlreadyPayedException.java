package com.vlc.academy.Cinema.src.Exceptions;

public class AlreadyPayedException extends Exception {

    public AlreadyPayedException(String message) {
        super(message);
    }

    public AlreadyPayedException() {
        super("You are trying to pay a booking that was already payed");
    }
}
