package com.vlc.academy.esercizio4.elezioni;

import java.util.HashSet;
import java.util.Set;

public class Elezione2 {
    private Set<Cittadino> elettori = new HashSet<>();
    private Set<Lista> liste = new HashSet<>();


    public Cittadino aggiungiElettore(String nome, String cognome) {
        Elettore e = new Elettore(nome, cognome);
        elettori.add(e);
        return e;
    }

    public Set<Cittadino> getElettori() {
        return elettori;
    }

    public Cittadino getElettore(String nome, String cognome) {
        return elettori
                .stream()
                .filter(e -> e.getNome().equals(nome) && e.getCognome().equals(cognome))
                .findFirst().orElse(null);
    }

    public void registraLista(Lista lista) {
        if (liste.contains(lista)) {
            System.out.println("Lista già presente");
            return;
        }
        liste.add(lista);
    }

    /**
     * Il cittadino votante esprime un voto per la lista ed
     * un voto di preferenza per il candidato identificato
     * da nome e cognome
     *
     * @throws TentatoDoppioVoto se il cittadino ha già votato
     * @throws TaglioNonPermesso se il candidato per cui si esprime
     *                           la preferenza non appartiene alla lista
     */
    public void vota(Cittadino votante, String lista, String nome, String cognome)
            throws TentatoDoppioVoto, TaglioNonPermesso, CandidatoNonValido {

        if (!(votante instanceof Elettore)) {
            throw new CandidatoNonValido("Il candidato non è elegibile a votare");
        }
    }


}
