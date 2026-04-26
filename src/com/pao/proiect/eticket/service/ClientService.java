package com.pao.proiect.eticket.service;

import com.pao.proiect.eticket.exception.ClientNegasitException;
import com.pao.proiect.eticket.model.Client;

import java.util.*;

public class ClientService {

    private static ClientService instance;

    private final Map<Integer, Client> clientiById;

    private ClientService() {
        clientiById = new HashMap<>();
    }

    public static ClientService getInstance() {
        if (instance == null) {
            instance = new ClientService();
        }
        return instance;
    }

    public void adaugaClient(Client client) {
        if (client == null) throw new IllegalArgumentException("Clientul nu poate fi null.");
        clientiById.put(client.getId(), client);
        System.out.println("Client inregistrat: " + client.getNume());
    }

    public void stergeClient(int id) throws ClientNegasitException {
        Client c = cautaDupaId(id);
        clientiById.remove(id);
        System.out.println("Client eliminat: " + c.getNume());
    }

    // Cauta un client dupa id
    public Client cautaDupaId(int id) throws ClientNegasitException {
        Client c = clientiById.get(id);
        if (c == null) throw new ClientNegasitException(id);
        return c;
    }

    public List<Client> cautaDupaNume(String cuvant) {
        List<Client> rezultat = new ArrayList<>();
        for (Client c : clientiById.values()) {
            if (c.getNume().toLowerCase().contains(cuvant.toLowerCase())) {
                rezultat.add(c);
            }
        }
        Collections.sort(rezultat); // sortare Comparable (alfabetic)
        return rezultat;
    }

    // Returneaza toti clientii sortati alfabetic
    public List<Client> listeazaToti() {
        List<Client> toti = new ArrayList<>(clientiById.values());
        Collections.sort(toti);
        return toti;
    }

    public List<Client> topDupaCumparaturi(int n) {
        List<Client> toti = new ArrayList<>(clientiById.values());
        toti.sort((a, b) -> Integer.compare(b.getNrBileteCumparate(), a.getNrBileteCumparate()));
        return toti.subList(0, Math.min(n, toti.size()));
    }
}
