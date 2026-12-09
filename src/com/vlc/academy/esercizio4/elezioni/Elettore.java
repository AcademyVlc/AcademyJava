package com.vlc.academy.esercizio4.elezioni;

public class Elettore implements Cittadino{
    private final String nome;
    private final String cognome;
    private boolean votato,capolista,candidato;
    private long numeroVoti;

    public Elettore(String nome, String cognome) throws  WrongInputException {
        if(isVuoto(nome) || isVuoto(cognome)){throw new WrongInputException("Nome o cognome non validi");}
        this.nome = nome;
        this.cognome = cognome;
        this.votato=false;
        this.capolista=false;
        this.candidato=false;
        this.numeroVoti=0;
    }
    private static boolean isVuoto(String s) {

        return s == null || s.isBlank();
    }

    public void setCapolista(boolean capolista) {
        this.capolista = capolista;
    }

    public void setCandidato(boolean candidato) {
        this.candidato = candidato;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getCognome() {
        return cognome;
    }

    @Override
    public boolean haVotato() {
        return votato;
    }

    @Override
    public boolean isCapolista() {
        return capolista;
    }

    @Override
    public boolean isCandidato() {
        return candidato;
    }

    @Override
    public long getNumeroVoti() {
        return numeroVoti;
    }

    @Override public String toString() { return nome + " " + cognome; }

    public void setHaVotato() { this.votato = true; }
    public void addVotoRicevuto() { this.numeroVoti++; }
}