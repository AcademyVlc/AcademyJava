package com.vlc.academy.Cinema.src.Exceptions;

public class IllegalScreeningInput extends Exception {

    public IllegalScreeningInput(String message) {
        super(message);
    }

    public IllegalScreeningInput() {
        super("There is no such room or film");
    }
}
