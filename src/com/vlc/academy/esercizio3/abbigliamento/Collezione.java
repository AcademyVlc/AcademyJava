package com.vlc.academy.esercizio3.abbigliamento;

import java.util.ArrayList;
import java.util.List;

public class Collezione {
	private final List<Capo> capi=new ArrayList<>();

	public void add(Capo capo) {

		if(!this.capi.contains(capo)) {
			capi.add(capo);
		}

	}

    public List<Capo> getCapi() {
        return capi;
    }

    public List<Capo> trova(Colore colore) {

		return capi
				.stream()
				.filter(c->c.getColore().equals(colore))
				.toList();
	}

	public List<Capo> trova(Materiale materiale) {
		return capi
				.stream()
				.filter(c->c.getMateriale().equals(materiale))
				.toList();
	}

	public List<Capo> trova(Modello modello) {
		return capi
				.stream()
				.filter(c->c.getModello().equals(modello))
				.toList();
	}

}
