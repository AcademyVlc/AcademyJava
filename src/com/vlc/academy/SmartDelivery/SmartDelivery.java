package com.vlc.academy.SmartDelivery;

import com.vlc.academy.SmartDelivery.Exceptions.IdDuplicatoException;
import com.vlc.academy.SmartDelivery.Exceptions.WrongInputException;

import java.util.ArrayList;
import java.util.List;

public class SmartDelivery {
    private final List<Cliente> customers = new ArrayList<>();

    public void registraCliente(Cliente cus) throws IdDuplicatoException {
        if (cus == null) {
            throw new WrongInputException("Cliente null");
        }
        if (cercaCliente(cus.getId()) != null) {
            throw new IdDuplicatoException("ID gia' presente: " + cus.getId());
        }
        customers.add(cus);
    }

    // restituisce null se non trovato
    public Cliente cercaCliente(String id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst().orElse(null);
    }
}
