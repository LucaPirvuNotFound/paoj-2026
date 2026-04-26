package com.pao.proiect.eticket.model;

import java.time.LocalDateTime;

public class Spectacol extends Eveniment {

    private String regizor;
    private String trupa;
    private int durataMinute;

    public Spectacol(int id, String titlu, LocalDateTime dataOra, Locatie locatie,
                     Organizator organizator, int capacitate, double pretBilet,
                     String regizor, String trupa, int durataMinute) {
        super(id, titlu, dataOra, locatie, organizator, capacitate, pretBilet);
        this.regizor = regizor;
        this.trupa = trupa;
        this.durataMinute = durataMinute;
    }

    @Override
    public String getCategorie() {
        return "Spectacol";
    }

    public String getRegizor() { return regizor; }
    public String getTrupa() { return trupa; }
    public int getDurataMInute() { return durataMinute; }

    public void setRegizor(String regizor) { this.regizor = regizor; }
    public void setTrupa(String trupa) { this.trupa = trupa; }
    public void setDurataMinute(int durataMinute) { this.durataMinute = durataMinute; }

    @Override
    public String toString() {
        return super.toString() + ", regizor=" + regizor + ", trupa=" + trupa + ", durata=" + durataMinute + " min";
    }
}
