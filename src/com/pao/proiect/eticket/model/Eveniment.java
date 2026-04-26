package com.pao.proiect.eticket.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Eveniment implements Comparable<Eveniment> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private int id;
    private String titlu;
    private LocalDateTime dataOra;
    private Locatie locatie;
    private Organizator organizator;
    private int capacitate;
    private int bileteVandute;
    private double pretBilet;

    public Eveniment(int id, String titlu, LocalDateTime dataOra, Locatie locatie,
                     Organizator organizator, int capacitate, double pretBilet) {
        this.id = id;
        this.titlu = titlu;
        this.dataOra = dataOra;
        this.locatie = locatie;
        this.organizator = organizator;
        this.capacitate = capacitate;
        this.bileteVandute = 0;
        this.pretBilet = pretBilet;
    }
    public abstract String getCategorie();

    public boolean areBileteDisponibile() {
        return bileteVandute < capacitate;
    }

    public int getBileteRamase() {
        return capacitate - bileteVandute;
    }

    public void inregistreazaVanzare() {
        bileteVandute++;
    }

    public void anuleazaBilet() {
        if (bileteVandute > 0) bileteVandute--;
    }

    @Override
    public int compareTo(Eveniment other) {
        return this.dataOra.compareTo(other.dataOra);
    }

    public int getId() { return id; }
    public String getTitlu() { return titlu; }
    public LocalDateTime getDataOra() { return dataOra; }
    public Locatie getLocatie() { return locatie; }
    public Organizator getOrganizator() { return organizator; }
    public int getCapacitate() { return capacitate; }
    public int getBileteVandute() { return bileteVandute; }
    public double getPretBilet() { return pretBilet; }

    public void setTitlu(String titlu) { this.titlu = titlu; }
    public void setDataOra(LocalDateTime dataOra) { this.dataOra = dataOra; }
    public void setLocatie(Locatie locatie) { this.locatie = locatie; }
    public void setPretBilet(double pretBilet) { this.pretBilet = pretBilet; }

    @Override
    public String toString() {
        return "[" + getCategorie() + "] id=" + id + ", titlu='" + titlu + "', data=" + dataOra.format(FORMATTER) + ", locatie=" + locatie.getNume()
                + ", pret=" + pretBilet + " RON" + ", bilete_ramase=" + getBileteRamase() + "/" + capacitate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Eveniment)) return false;
        Eveniment other = (Eveniment) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
