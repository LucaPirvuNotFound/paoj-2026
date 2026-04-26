package com.pao.proiect.eticket.service;

import com.pao.proiect.eticket.exception.BiletNedisponibilException;
import com.pao.proiect.eticket.exception.ClientNegasitException;
import com.pao.proiect.eticket.exception.EvenimentNegasitException;
import com.pao.proiect.eticket.model.*;

import java.time.LocalDateTime;
import java.util.*;

public class BiletService {

    private static BiletService instance;

    private final Set<Bilet> toateBiletele;

    // Map: idEveniment -> lista bilete pentru acel eveniment
    private final Map<Integer, List<Bilet>> biletePeEveniment;

    // Contor pentru generarea codurilor unice de bilet
    private int contorCod;

    private BiletService() {
        toateBiletele = new LinkedHashSet<>();
        biletePeEveniment = new HashMap<>();
        contorCod = 1;
    }

    public static BiletService getInstance() {
        if (instance == null) {
            instance = new BiletService();
        }
        return instance;
    }

    public Bilet cumparaBilet(int idClient, int idEveniment)
            throws ClientNegasitException, EvenimentNegasitException, BiletNedisponibilException {

        ClientService clientService = ClientService.getInstance();
        EvenimentService evenimentService = EvenimentService.getInstance();

        Client client = clientService.cautaDupaId(idClient);
        Eveniment eveniment = evenimentService.cautaDupaId(idEveniment);

        // Verifica disponibilitatea
        if (!eveniment.areBileteDisponibile()) {
            throw new BiletNedisponibilException(eveniment.getTitlu(), eveniment.getCapacitate());
        }

        CodBilet cod = new CodBilet("ET", contorCod++);

        Bilet bilet = new Bilet(cod, eveniment, client, LocalDateTime.now(), eveniment.getPretBilet());

        eveniment.inregistreazaVanzare();
        client.adaugaBilet(bilet);

        toateBiletele.add(bilet);
        biletePeEveniment.computeIfAbsent(idEveniment, k -> new ArrayList<>()).add(bilet);

        System.out.println("Bilet cumparat cu succes: " + cod + " pentru " + client.getNume() + " la '" + eveniment.getTitlu() + "'");
        return bilet;
    }

    // Anuleaza un bilet dupa codul complet
    public void anuleazaBilet(String codComplet) throws EvenimentNegasitException {
        Bilet gasit = null;
        for (Bilet b : toateBiletele) {
            if (b.getCod().getCodComplet().equals(codComplet) && b.esteActiv()) {
                gasit = b;
                break;
            }
        }
        if (gasit == null) {
            throw new EvenimentNegasitException("Biletul cu codul " + codComplet + " nu a fost gasit sau este deja anulat.");
        }
        gasit.anuleaza();
        gasit.getEveniment().anuleazaBilet();
        System.out.println("Bilet anulat: " + codComplet);
    }

    // Returneaza toate biletele unui client, sortate dupa data achizitiei
    public List<Bilet> bileteleClientului(int idClient) throws ClientNegasitException {
        ClientService.getInstance().cautaDupaId(idClient); // valideaza clientul
        List<Bilet> rezultat = new ArrayList<>();
        for (Bilet b : toateBiletele) {
            if (b.getClient().getId() == idClient) {
                rezultat.add(b);
            }
        }
        Collections.sort(rezultat);
        return rezultat;
    }

    // Returneaza toate biletele unui eveniment
    public List<Bilet> bileteleEvenimentului(int idEveniment) throws EvenimentNegasitException {
        EvenimentService.getInstance().cautaDupaId(idEveniment); // valideaza evenimentul
        return new ArrayList<>(biletePeEveniment.getOrDefault(idEveniment, new ArrayList<>()));
    }

    // Verifica daca un bilet este valid dupa cod
    public boolean verificaValiditateBilet(String codComplet) {
        for (Bilet b : toateBiletele) {
            if (b.getCod().getCodComplet().equals(codComplet)) {
                return b.esteActiv();
            }
        }
        return false;
    }

    public Set<Bilet> listeazaToate() {
        return Collections.unmodifiableSet(toateBiletele);
    }
}
