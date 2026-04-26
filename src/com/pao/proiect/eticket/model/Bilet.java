package com.pao.proiect.eticket.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Biletul cumparat de un client pentru un eveniment
public class Bilet implements Comparable<Bilet> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public enum StatusBilet {
        ACTIV, ANULAT, FOLOSIT
    }

    private final CodBilet cod; // identificatorul imutabil al biletului
    private final Eveniment eveniment;
    private final Client client;
    private final LocalDateTime dataAchizitie;
    private final double pretPlatit;
    private StatusBilet status;

    public Bilet(CodBilet cod, Eveniment eveniment, Client client,
                 LocalDateTime dataAchizitie, double pretPlatit) {
        this.cod = cod;
        this.eveniment = eveniment;
        this.client = client;
        this.dataAchizitie = dataAchizitie;
        this.pretPlatit = pretPlatit;
        this.status = StatusBilet.ACTIV;
    }

    public void anuleaza() {
        this.status = StatusBilet.ANULAT;
    }

    public void marcheazaFolosit() {
        this.status = StatusBilet.FOLOSIT;
    }

    public boolean esteActiv() {
        return status == StatusBilet.ACTIV;
    }

    // Sortare dupa data achizitiei (cel mai recent primul)
    @Override
    public int compareTo(Bilet other) {
        return other.dataAchizitie.compareTo(this.dataAchizitie);
    }

    public CodBilet getCod() { return cod; }
    public Eveniment getEveniment() { return eveniment; }
    public Client getClient() { return client; }
    public LocalDateTime getDataAchizitie() { return dataAchizitie; }
    public double getPretPlatit() { return pretPlatit; }
    public StatusBilet getStatus() { return status; }

    @Override
    public String toString() {
        return "Bilet{cod=" + cod + ", eveniment='" + eveniment.getTitlu() + "', client=" + client.getNume() + ", data=" + dataAchizitie.format(FORMATTER)
                + ", pret=" + pretPlatit + " RON" + ", status=" + status + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Bilet)) return false;
        Bilet other = (Bilet) obj;
        return this.cod.equals(other.cod);
    }

    @Override
    public int hashCode() {
        return cod.hashCode();
    }
}
