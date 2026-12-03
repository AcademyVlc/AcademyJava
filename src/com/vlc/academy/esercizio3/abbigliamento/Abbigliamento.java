package com.vlc.academy.esercizio3.abbigliamento;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Abbigliamento {
	private final Map<String, Modello> modelli=new HashMap<>();
	private final Map<String, Colore> colori=new HashMap<>();
	private final Map<String, Materiale> materiali=new HashMap<>();
	private final Map<String, Capo> capi=new HashMap<>();
	private final Map<String, Collezione> collezioni=new HashMap<>();
	
	public void leggiFile(String fileName) throws IOException {
        BufferedReader br;
        try {
            br = new BufferedReader(new FileReader(fileName)
            );
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        String line;

		while ((line = br.readLine()) != null) {

			String[] dati = line.split(";");

			if (dati.length == 0) continue;

			switch (dati[0]) {

				case "MOD":
					if (dati.length == 4) {
						Modello modello = new Modello(dati[1],
								Double.parseDouble(dati[2]),
								Double.parseDouble(dati[3])
						);

						modelli.put(dati[1], modello);
					}
					break;

				case "MAT":
					if (dati.length == 3) {
						Materiale materiale = new Materiale(dati[1],
								Double.parseDouble(dati[2]));

						materiali.put(dati[1], materiale);
					}
					break;

				case "COL":
					if (dati.length == 2) {

						Colore colore = new Colore(dati[1]);
						colori.put(dati[1], colore);

					} else if (dati.length > 2) {

						Collezione collezione = new Collezione();

						for (int i = 2; i < dati.length; i++) {
							Capo capo = capi.get(dati[i]);

							if (capo != null) {
								collezione.add(capo);
							}
						}

						collezioni.put(dati[1], collezione);
					}
					break;

				case "CAP":
					if (dati.length == 5) {

						Materiale mat = materiali.get(dati[3]);
						Modello m = modelli.get(dati[2]);
						Colore c = colori.get(dati[4]);

						if (m != null && mat != null && c != null) {
							Capo capo = new Capo(mat,m, c);
							capi.put(dati[1], capo);
						}
					}
					break;
			}
		}

		br.close();
	}
	public Modello getModello(String nome) {
		return modelli.get(nome);
	}

	public Colore getColore(String nome) {
		return colori.get(nome);
	}

	public Materiale getMateriale(String nome) {
		return materiali.get(nome);
	}

	public Capo getCapo(String nome) {
		return capi.get(nome);
	}

	public Collezione getCollezione(String nome) {
		return collezioni.get(nome);
	}

	public static void stampaCapi(List<Capo> capi) {

		if (capi == null || capi.isEmpty()) {
			System.out.println("Nessun capo trovato");
			return;
		}

		for (Capo capo : capi) {
			System.out.println(capo + " - " + capo.prezzo());
		}
	}

	public static void stampaCollezioni(Collezione col) {

		if (col == null) {
			System.out.println("Nessun risultato (null)");
			return;
		}

		stampaCapi(col.getCapi());
	}

}