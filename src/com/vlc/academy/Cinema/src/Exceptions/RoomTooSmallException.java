package com.vlc.academy.Cinema.src.Exceptions;

public class RoomTooSmallException extends Exception {

    public RoomTooSmallException(String message) {
        super(message);
    }

    public RoomTooSmallException() {
        super("Room must have at least 20 seats");
    }
}
