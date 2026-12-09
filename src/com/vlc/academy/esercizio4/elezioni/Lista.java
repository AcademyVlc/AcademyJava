package com.vlc.academy.esercizio4.elezioni;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;


public class Lista {
	private Elezione elezione;
	private String nome,motto;
	private Cittadino capo;
	private Set<Cittadino> candidati=new HashSet<>();
	private int numeroVoti;

	public Lista(String nome, String motto) throws WrongInputException {
		if(isVuoto(nome) || isVuoto(motto) ){throw new WrongInputException("Nome o motto non valido");}
		this.nome = nome;
		this.motto = motto;
		this.numeroVoti=0;
	}

	private static boolean isVuoto(String s) {

		return s == null || s.isBlank();
	}

    public void setElezione(Elezione elezione) {
        this.elezione = elezione;
    }

    public String getNome(){
		return this.nome;
	}

	public String getMotto(){
		return this.motto;
	}
	
	public void assegnaCapolista(Cittadino cit)
            throws CandidatoNonValido, WrongInputException {
		if(cit==null) throw new WrongInputException("Cittadino null");
		if (!(cit instanceof Elettore)){
			throw new CandidatoNonValido("Il candidato non è elegibile a votazione");
		}
		if(cit.isCapolista() || cit.isCandidato()) throw new CandidatoNonValido("Il candidato non e'valido");


		Elettore e = (Elettore) cit;
		capo = cit;
		e.setCapolista(true);
		e.setCandidato(true);

	}

	public void aggiungiCandidato(Cittadino cit)
			throws CandidatoNonValido {
		if (cit==null || !(cit instanceof Elettore e)){
			throw new CandidatoNonValido("Il candidato non è elegibile a votazione");
		}
		if(cit.isCandidato()) throw new CandidatoNonValido("Il candidato è già in lista");

		candidati.add(cit);
        e.setCandidato(true);

	}

	public Cittadino getCapolista(){
		return capo;
	}

	public Collection getCandidati(){
		return candidati;
	}

	public boolean isPresenteInLista(Cittadino cit){
		if(capo==cit) return true;
		return candidati
				.stream()
				.anyMatch(c -> c.equals(cit));
	}
	
	
	public long getNumeroVoti(){
		return numeroVoti;
	}

	public void addVotoDentroLista(){
		this.numeroVoti++;
	}

	public double getPercentualeVoti(){
		return
		100* (double) this.getNumeroVoti() / (double) elezione.getNumeroVotanti();
	}

	@Override public String toString() { return nome; }

}
