package com.vlc.academy.Cinema.src.Exceptions;

public class NotEnoughSpaceException extends Exception {

    public NotEnoughSpaceException(String message) {
        super(message);
    }

    public NotEnoughSpaceException() {
        super("There is not enough space for this many people");
    }
}
