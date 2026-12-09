package com.vlc.academy.esercizio4.elezioni;

import java.util.*;
import java.util.stream.Collectors;

public class Elezione{

	private final Map<Cittadino,Integer> elettori=new HashMap<>();
	final Map<Lista,Integer> liste=new HashMap<>();


	public Cittadino aggiungiElettore(String nome, String cognome) throws WrongInputException {
		if(getElettore(nome, cognome) != null) { throw new WrongInputException("Cittadino gia' presente");}

		Elettore e = new Elettore(nome, cognome);
		elettori.put(e,0);
		return e;
	}

	public Cittadino getElettore(String nome, String cognome) {
		return elettori.keySet()
				.stream()
				.filter(e -> e.getNome().equals(nome) && e.getCognome().equals(cognome))
				.findFirst().orElse(null);
	}

	public Set<Cittadino> getElettori() {
		return elettori.keySet();
	}

	public void registraLista(Lista lista) throws WrongInputException {
		if (liste.containsKey(lista)) {
			throw new WrongInputException("Lista gia' presente");
		}
		lista.setElezione(this);
		liste.put(lista,0);
	}

	public void vota(Cittadino votante, String lista, String nomeCandidato, String cognomeCandidato)
			throws CandidatoNonValido, TentatoDoppioVoto, TaglioNonPermesso, WrongInputException {
		checkErroriVotazione(votante, lista);
		Lista l = getLista(lista);
		Cittadino votato = getElettore(nomeCandidato, cognomeCandidato);
		if (votato == null) throw new CandidatoNonValido("Candidato inesistente");
		if (!l.isPresenteInLista(votato)) throw new TaglioNonPermesso("Candidato non in lista");
		registraVoto(votante, l, votato);
	}

	public void vota(Cittadino votante, String lista)
			throws CandidatoNonValido, TentatoDoppioVoto, TaglioNonPermesso, WrongInputException {
		checkErroriVotazione(votante, lista);
		Lista l = getLista(lista);
		if (l.getCapolista() == null) throw new CandidatoNonValido("La lista non ha un capolista");
		registraVoto(votante, l, l.getCapolista());
	}

	private void registraVoto(Cittadino votante, Lista l, Cittadino votato) {
		((Elettore) votato).addVotoRicevuto();
		elettori.put(votato, elettori.get(votato) + 1);
		addVotoLista(l);
		((Elettore) votante).setHaVotato();
	}

	private void checkErroriVotazione(Cittadino votante, String lista)
			throws CandidatoNonValido, WrongInputException, TentatoDoppioVoto {
		if (!(votante instanceof Elettore)) throw new CandidatoNonValido("Non e' un elettore valido");
		if (getLista(lista) == null) throw new WrongInputException("Lista non presente");
		if (votante.haVotato()) throw new TentatoDoppioVoto("Ha gia' votato");
	}


	private Lista getLista(String lista) {

		return liste.keySet()
				.stream()
				.filter(l -> l.getNome().equals(lista))
				.findFirst().orElse(null);

    }

	
	public long getNumeroVotanti(){
		return liste
				.values()
				.stream()
				.mapToInt(Integer::intValue)
				.sum();
	}

	public void addVotoLista(Lista l) {
		liste.put(l, liste.get(l) + 1);
		l.addVotoDentroLista();
	}
	
	public Collection<Lista> getRisultatiListe(){
		return liste
				.entrySet()
				.stream()
				.sorted(Map.Entry.<Lista,Integer>comparingByValue().reversed())
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
	}

	public Collection<Cittadino> getRisultatiCandidati(){
		return elettori.entrySet()
				.stream()
				.filter(e -> e.getKey().isCandidato())
				.sorted(Map.Entry.<Cittadino,Integer>comparingByValue().reversed())
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
	}

}
