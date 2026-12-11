package com.vlc.academy.Cinema.src.Exceptions;

public class OccupiedRoomException extends Exception {

    public OccupiedRoomException(String message) {
        super(message);
    }

    public OccupiedRoomException() {
        super("There is already a screening at that time!");
    }
}
