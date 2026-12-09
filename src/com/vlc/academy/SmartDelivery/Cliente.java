package com.vlc.academy.SmartDelivery;

import com.vlc.academy.SmartDelivery.Exceptions.WrongInputException;

public class Cliente {
    private final String id;
    private final String name;
    private final String surname;
    private final String email;
    private final String address;

    public Cliente(String id, String name, String surname, String email, String address) {
        if (isVuoto(id) || isVuoto(name) || isVuoto(surname) || isVuoto(email) || isVuoto(address)) {
            throw new WrongInputException("Invalid Input: errore inserimento campi Cliente");
        }
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.address = address;
    }

    private static boolean isVuoto(String s) {

        return s == null || s.isBlank();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }
}