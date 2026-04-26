package com.pao.proiect.eticket.model;

public class Locatie implements Comparable<Locatie> {

    private int id;
    private String nume;
    private String adresa;
    private String oras;
    private int capacitateMaxima;

    public Locatie(int id, String nume, String adresa, String oras, int capacitateMaxima) {
        this.id = id;
        this.nume = nume;
        this.adresa = adresa;
        this.oras = oras;
        this.capacitateMaxima = capacitateMaxima;
    }

    public int getId() { return id; }
    public String getNume() { return nume; }
    public String getAdresa() { return adresa; }
    public String getOras() { return oras; }
    public int getCapacitateMaxima() { return capacitateMaxima; }

    public void setNume(String nume) { this.nume = nume; }
    public void setAdresa(String adresa) { this.adresa = adresa; }
    public void setOras(String oras) { this.oras = oras; }
    public void setCapacitateMaxima(int capacitateMaxima) { this.capacitateMaxima = capacitateMaxima; }

    @Override
    public int compareTo(Locatie other) {
        return Integer.compare(other.capacitateMaxima, this.capacitateMaxima);
    }

    @Override
    public String toString() {
        return "Locatie{id=" + id + ", nume='" + nume + "', adresa='" + adresa
                + "', oras='" + oras + "', capacitate=" + capacitateMaxima + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Locatie)) return false;
        Locatie other = (Locatie) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
