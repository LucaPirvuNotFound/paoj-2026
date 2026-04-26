package com.pao.proiect.eticket.model;

import java.time.LocalDateTime;

public class Concert extends Eveniment {

    private String artist;
    private String gen;

    public Concert(int id, String titlu, LocalDateTime dataOra, Locatie locatie,
                   Organizator organizator, int capacitate, double pretBilet,
                   String artist, String gen) {
        super(id, titlu, dataOra, locatie, organizator, capacitate, pretBilet);
        this.artist = artist;
        this.gen = gen;
    }

    @Override
    public String getCategorie() {
        return "Concert";
    }

    public String getArtist() { return artist; }
    public String getGen() { return gen; }

    public void setArtist(String artist) { this.artist = artist; }
    public void setGen(String gen) { this.gen = gen; }

    @Override
    public String toString() {
        return super.toString() + ", artist=" + artist + ", gen=" + gen;
    }
}
