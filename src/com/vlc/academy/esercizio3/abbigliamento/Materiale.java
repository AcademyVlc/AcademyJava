package com.vlc.academy.esercizio3.abbigliamento;

public class Materiale {
	private final String nome;
	private final double costoAlMetroQuadro;

    public Materiale(String nome, double costoAlMetroQuadro) {
        if(nome==null || costoAlMetroQuadro<=0) throw new IllegalArgumentException();
        this.nome = nome;
        this.costoAlMetroQuadro = costoAlMetroQuadro;
    }

    public String getNome() {
        return nome;
    }

    public double getCosto() {
        return costoAlMetroQuadro;
    }

	@Override
	public String toString() {
		return nome;
	}
}
