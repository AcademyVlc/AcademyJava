package com.vlc.academy.SmartDelivery;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class ReportService {
    private final SpedizioneService service;

    public ReportService(SpedizioneService service) {
        this.service = service;
    }

    public int numeroTotale() {
        return service.getTutteLeSpedizioni().size();
    }

    public Map<String, Long> numeroPerTipologia() {
        return service
                .getTutteLeSpedizioni()
                .stream()
                .collect(Collectors.groupingBy(Spedizione::getTipologia, TreeMap::new, Collectors.counting()));
    }

    public Map<StatoSpedizione, Long> numeroPerStato() {
        Map<StatoSpedizione, Long> mappa = new EnumMap<>(StatoSpedizione.class);
        for (StatoSpedizione stato : StatoSpedizione.values()) {
            mappa.put(stato, 0L);
        }
        service
                .getTutteLeSpedizioni()
                .forEach(s -> mappa.merge(s.getStato(), 1L, Long::sum));
        return mappa;
    }

    public double ricaviConsegnate() {
        return service
                .getTutteLeSpedizioni()
                .stream()
                .filter(s -> s.getStato() == StatoSpedizione.CONSEGNATA)
                .mapToDouble(Spedizione::calcolaCosto)
                .sum();
    }

    public Optional<Spedizione> piuCostosaNonAnnullata() {
        return service
                .getTutteLeSpedizioni()
                .stream()
                .filter(s -> s.getStato() != StatoSpedizione.ANNULLATA)
                .max((a, b) -> Double.compare(a.calcolaCosto(), b.calcolaCosto()));
    }

    public List<Spedizione> assicurateNonAnnullate() {
        return service
                .getTutteLeSpedizioni()
                .stream()
                .filter(s -> s.getStato() != StatoSpedizione.ANNULLATA)
                .filter(s -> s instanceof Assicurabile a && a.isAssicurata())
                .toList();
    }
}
