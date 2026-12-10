package com.vlc.academy.Cinema.src.Exceptions;

public class IllegalTimeRangeException extends Exception {

    public IllegalTimeRangeException(String message) {
        super(message);
    }

    public IllegalTimeRangeException() {
        super("Cinema can't be open in this time range ");
    }
}
