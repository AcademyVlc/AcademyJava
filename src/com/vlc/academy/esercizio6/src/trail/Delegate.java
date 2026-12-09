package com.vlc.academy.esercizio6.src.trail;

public class Delegate {
    private final String name,surname,id;

    public Delegate(String name, String surname, String id) {
        this.name = name;
        this.surname = surname;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return surname + "," + name + "," + id;
    }
}
