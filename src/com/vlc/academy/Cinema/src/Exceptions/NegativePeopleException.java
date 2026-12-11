package com.vlc.academy.Cinema.src.Exceptions;

public class NegativePeopleException extends Exception {
    public NegativePeopleException(String message) {
        super(message);
    }

    public NegativePeopleException() {
        super("You inserted a negative number of people");
    }

}
