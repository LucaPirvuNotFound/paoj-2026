package com.pao.proiect.eticket.model;

public abstract class Persoana {

    private int id;
    private String nume;
    private String email;
    private String telefon;

    public Persoana(int id, String nume, String email, String telefon) {
        this.id = id;
        this.nume = nume;
        this.email = email;
        this.telefon = telefon;
    }

    public abstract String getRol();

    public int getId() { return id; }
    public String getNume() { return nume; }
    public String getEmail() { return email; }
    public String getTelefon() { return telefon; }

    public void setNume(String nume) { this.nume = nume; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    @Override
    public String toString() {
        return "[" + getRol() + "] id=" + id + ", nume=" + nume + ", email=" + email + ", telefon=" + telefon;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Persoana)) return false;
        Persoana other = (Persoana) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
