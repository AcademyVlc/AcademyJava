package com.vlc.academy.esercizio3.abbigliamento;

public class Modello {
	private final String nome;
	private final double costoFisso;
	private final double quantitaTessuto;

    public Modello(String nome, double costoFisso, double quantitaTessuto) {
        if(nome==null || costoFisso<=0 || quantitaTessuto<=0) throw new IllegalArgumentException();
        this.nome = nome;
        this.costoFisso = costoFisso;
        this.quantitaTessuto = quantitaTessuto;
    }

    public String getNome() {
        return nome;
    }

    public double getCosto() {
        return costoFisso;
    }

    public double getQuantita() {
        return quantitaTessuto;
    }

	@Override
	public String toString() {
		return nome;
	}
}
