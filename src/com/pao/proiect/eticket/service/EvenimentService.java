package com.pao.proiect.eticket.service;

import com.pao.proiect.eticket.exception.EvenimentNegasitException;
import com.pao.proiect.eticket.model.Eveniment;

import java.util.*;

public class EvenimentService {

    private static EvenimentService instance;

    private final Map<Integer, Eveniment> evenimenteById;

    private final Map<String, List<Eveniment>> evenimenteByCategorie;

    private EvenimentService() {
        evenimenteById = new HashMap<>();
        evenimenteByCategorie = new HashMap<>();
    }

    public static EvenimentService getInstance() {
        if (instance == null) {
            instance = new EvenimentService();
        }
        return instance;
    }

    public void adaugaEveniment(Eveniment eveniment) {
        if (eveniment == null) throw new IllegalArgumentException("Evenimentul nu poate fi null.");
        evenimenteById.put(eveniment.getId(), eveniment);
        evenimenteByCategorie.computeIfAbsent(eveniment.getCategorie(), k -> new ArrayList<>()).add(eveniment);
        System.out.println("Eveniment adaugat: " + eveniment.getTitlu());
    }

    public void stergeEveniment(int id) throws EvenimentNegasitException {
        Eveniment ev = cautaDupaId(id);
        evenimenteById.remove(id);
        List<Eveniment> lista = evenimenteByCategorie.get(ev.getCategorie());
        if (lista != null) lista.remove(ev);
        System.out.println("Eveniment sters: " + ev.getTitlu());
    }

    public Eveniment cautaDupaId(int id) throws EvenimentNegasitException {
        Eveniment ev = evenimenteById.get(id);
        if (ev == null) throw new EvenimentNegasitException(id);
        return ev;
    }

    public List<Eveniment> listeazaToate() {
        List<Eveniment> toate = new ArrayList<>(evenimenteById.values());
        Collections.sort(toate);
        return toate;
    }

    public List<Eveniment> listeazaDupaCategorie(String categorie) {
        List<Eveniment> lista = evenimenteByCategorie.getOrDefault(categorie, new ArrayList<>());
        List<Eveniment> copie = new ArrayList<>(lista);
        Collections.sort(copie);
        return copie;
    }

    public List<Eveniment> cautaDupaTitlu(String cuvant) {
        List<Eveniment> rezultat = new ArrayList<>();
        for (Eveniment ev : evenimenteById.values()) {
            if (ev.getTitlu().toLowerCase().contains(cuvant.toLowerCase())) {
                rezultat.add(ev);
            }
        }
        Collections.sort(rezultat);
        return rezultat;
    }

    public List<Eveniment> topDupaVanzari(int n) {
        List<Eveniment> toate = new ArrayList<>(evenimenteById.values());
        toate.sort((a, b) -> Integer.compare(b.getBileteVandute(), a.getBileteVandute()));
        return toate.subList(0, Math.min(n, toate.size()));
    }

    public Map<String, List<Eveniment>> getEvenimenteByCategorie() {
        return Collections.unmodifiableMap(evenimenteByCategorie);
    }
}
