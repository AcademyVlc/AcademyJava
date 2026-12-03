package com.vlc.academy.esercizio2.libreria;

public class Editore {
    private final String nome;
    private final int tempoConsegna;
    private final String email;

    public Editore(String nome, int tempoConsegna, String email) {
    this.nome = nome;
    this.tempoConsegna = tempoConsegna;
    this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public int getTempoConsegna() {
        return tempoConsegna;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "{Editore " + nome + ", email= " + email +"}";
    }
}
