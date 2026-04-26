package com.pao.proiect.eticket.model;

public class Organizator extends Persoana {

    private String companie;

    public Organizator(int id, String nume, String email, String telefon, String companie) {
        super(id, nume, email, telefon);
        this.companie = companie;
    }

    @Override
    public String getRol() {
        return "Organizator";
    }

    public String getCompanie() { return companie; }
    public void setCompanie(String companie) { this.companie = companie; }

    @Override
    public String toString() {
        return super.toString() + ", companie=" + companie;
    }
}
