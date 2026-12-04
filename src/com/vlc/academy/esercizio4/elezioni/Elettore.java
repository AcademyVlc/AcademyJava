package com.vlc.academy.esercizio4.elezioni;

public class Elettore implements Cittadino{
    private String nome,cognome;
    private boolean votato,capolista,candidato;

    public Elettore(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        this.votato=false;
        this.capolista=false;
        this.candidato=false;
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

    //TODO
    @Override
    public long getNumeroVoti() {
        return 0;
    }
}
