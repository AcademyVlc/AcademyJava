package com.vlc.academy.esercizio3.abbigliamento;

public class Colore {
	private final String nome;

    public Colore(String nome) {
        if(nome==null) throw new IllegalArgumentException();
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

	@Override
	public String toString() {
		return nome;
	}
}
