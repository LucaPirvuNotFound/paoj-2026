package com.pao.proiect.eticket;

import com.pao.proiect.eticket.exception.BiletNedisponibilException;
import com.pao.proiect.eticket.exception.ClientNegasitException;
import com.pao.proiect.eticket.exception.EvenimentNegasitException;
import com.pao.proiect.eticket.model.*;
import com.pao.proiect.eticket.service.BiletService;
import com.pao.proiect.eticket.service.ClientService;
import com.pao.proiect.eticket.service.EvenimentService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // Instantele singleton
        EvenimentService evenimentService = EvenimentService.getInstance();
        ClientService clientService = ClientService.getInstance();
        BiletService biletService = BiletService.getInstance();

        
        // Locatii si organizatori pentru testat actiuni
        Locatie sala = new Locatie(1, "Sala Palatului", "Calea Victoriei 1", "Bucuresti", 4000);
        Locatie arena = new Locatie(2, "Arena Nationala", "Bulevardul Basarabia 37", "Bucuresti", 55000);
        Locatie teatru = new Locatie(3, "Teatrul National", "Bulevardul Nicolae Balcescu 2", "Bucuresti", 800);

        Organizator org1 = new Organizator(1, "Andrei Ionescu", "andrei@events.ro", "0721000001", "Events SRL");
        Organizator org2 = new Organizator(2, "Maria Popa", "maria@shows.ro", "0721000002", "ShowTime SA");

        System.out.println("ACTIUNEA 1: Adaugare evenimente");

        Concert concert1 = new Concert(1, "Jurnal de Tobe — Turneu National",
                LocalDateTime.of(2026, 6, 15, 20, 0),
                sala, org1, 4000, 150.0, "Jurnal de Tobe", "Rock");

        Concert concert2 = new Concert(2, "Voltaj Live",
                LocalDateTime.of(2026, 7, 20, 21, 0),
                arena, org2, 10000, 89.0, "Voltaj", "Pop");

        Spectacol spectacol1 = new Spectacol(3, "Hamlet",
                LocalDateTime.of(2026, 5, 30, 19, 0),
                teatru, org1, 800, 60.0,
                "Mihai Alexandrescu", "Trupa Nationalului", 120);

        // Concert mic cu capacitate 2 (pentru exceptii)
        Concert concertMic = new Concert(4, "Mini Jam Session",
                LocalDateTime.of(2026, 8, 1, 18, 0),
                teatru, org2, 2, 30.0, "DJ Urban", "Electronic");

        evenimentService.adaugaEveniment(concert1);
        evenimentService.adaugaEveniment(concert2);
        evenimentService.adaugaEveniment(spectacol1);
        evenimentService.adaugaEveniment(concertMic);
        System.out.println();
        
        System.out.println("ACTIUNEA 2: Inregistrare clienti");

        Client c1 = new Client(1, "Luca Pirvu", "lucap@mail.ro", "0740000001");
        Client c2 = new Client(2, "Lorena Bora", "boral@mail.ro", "0740000002");
        Client c3 = new Client(3, "Andrei Barbu", "barbone@mail.ro", "0740000003");

        clientService.adaugaClient(c1);
        clientService.adaugaClient(c2);
        clientService.adaugaClient(c3);

        System.out.println();

        
        // ACTIUNEA 3: Cumpara un bilet
        System.out.println("=== ACTIUNEA 3: Cumparare bilete ===");

        try {
            Bilet b1 = biletService.cumparaBilet(1, 1);
            Bilet b2 = biletService.cumparaBilet(2, 1);
            Bilet b3 = biletService.cumparaBilet(3, 3);
            biletService.cumparaBilet(1, 4);
            biletService.cumparaBilet(2, 4);
        } catch (ClientNegasitException | EvenimentNegasitException | BiletNedisponibilException e) {
            System.out.println("Eroare cumparare bilet: " + e.getMessage());
        }
        System.out.println();
        
        System.out.println("ACTIUNEA 4: Verificare disponibilitate");

        try {
            Eveniment ev = evenimentService.cautaDupaId(1);
            System.out.println("Eveniment: " + ev.getTitlu());
            System.out.println("Bilete ramase: " + ev.getBileteRamase() + " din " + ev.getCapacitate());
            System.out.println("Disponibil: " + (ev.areBileteDisponibile() ? "DA" : "NU"));
        } catch (EvenimentNegasitException e) {
            System.out.println("Eroare: " + e.getMessage());
        }
        System.out.println();
        
        System.out.println("ACTIUNEA 5: Listare toate evenimentele (cronologic)");

        List<Eveniment> toate = evenimentService.listeazaToate();
        for (Eveniment ev : toate) {
            System.out.println(ev);
        }

        System.out.println();
        
        System.out.println("ACTIUNEA 6: Cautare dupa titlu ('concert')");

        List<Eveniment> gasite = evenimentService.cautaDupaTitlu("concert");
        if (gasite.isEmpty()) {
            System.out.println("Nu s-au gasit evenimente cu termenul cautat.");
        } else {
            gasite.forEach(e -> System.out.println("  -> " + e.getTitlu()));
        }
        System.out.println();
        
        System.out.println("ACTIUNEA 7: Istoricul biletelor clientului");

        try {
            List<Bilet> bileteAlex = biletService.bileteleClientului(1);
            bileteAlex.forEach(b -> System.out.println("  " + b));
        } catch (ClientNegasitException e) {
            System.out.println("Eroare: " + e.getMessage());
        }
        System.out.println();
        
        System.out.println("ACTIUNEA 8: Anulare bilet ===");

        try {
            List<Bilet> bileteAlex = biletService.bileteleClientului(1);
            if (!bileteAlex.isEmpty()) {
                String cod = bileteAlex.get(bileteAlex.size() - 1).getCod().getCodComplet();
                biletService.anuleazaBilet(cod);
                System.out.println("Status bilet dupa anulare: " + bileteAlex.get(bileteAlex.size() - 1).getStatus());
            }
        } catch (ClientNegasitException | EvenimentNegasitException e) {
            System.out.println("Eroare: " + e.getMessage());
        }
        System.out.println();
        
        System.out.println("ACTIUNEA 9: Evenimente grupate pe categorie");

        Map<String, List<Eveniment>> peCategorie = evenimentService.getEvenimenteByCategorie();
        for (Map.Entry<String, List<Eveniment>> entry : peCategorie.entrySet()) {
            System.out.println("Categorie: " + entry.getKey());
            entry.getValue().forEach(e -> System.out.println("  - " + e.getTitlu()));
        }
        System.out.println();
        
        System.out.println("ACTIUNEA 10: Exceptie — capacitate depasita");

        try {
            // concertMic are capacitate 2, deja vandute 2 bilete => exceptie
            biletService.cumparaBilet(3, 4);
        } catch (BiletNedisponibilException e) {
            System.out.println("BiletNedisponibilException: " + e.getMessage());
        } catch (ClientNegasitException | EvenimentNegasitException e) {
            System.out.println("Alta exceptie: " + e.getMessage());
        }
        System.out.println();

        System.out.println("Top clienti dupa nr. bilete cumparate:");
        clientService.topDupaCumparaturi(3)
                .forEach(c -> System.out.println("  " + c.getNume() + " — " + c.getNrBileteCumparate() + " bilete"));

        System.out.println("Top evenimente dupa vanzari:");
        evenimentService.topDupaVanzari(3)
                .forEach(e -> System.out.println("  " + e.getTitlu() + " — " + e.getBileteVandute() + " bilete vandute"));
    }
}
