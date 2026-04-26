package com.pao.proiect.eticket.model;

// Nu poti sa o modifici dupa ce o creeze (nu are setteri si are variabile finale, sper ca asa voiai)
public final class CodBilet {

    private final String serie;
    private final int numar;
    private final String codComplet;

    public CodBilet(String serie, int numar) {
        if (serie == null || serie.isBlank()) {
            throw new IllegalArgumentException("Seria codului biletului nu poate fi goala.");
        }
        if (numar <= 0) {
            throw new IllegalArgumentException("Numarul codului biletului trebuie sa fie pozitiv.");
        }
        this.serie = serie.toUpperCase();
        this.numar = numar;
        // Codul complet se calculeaza o singura data la creare
        this.codComplet = this.serie + String.format("%06d", numar);
    }

    public String getSerie() { return serie; }
    public int getNumar() { return numar; }
    public String getCodComplet() { return codComplet; }

    @Override
    public String toString() {
        return codComplet;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CodBilet)) return false;
        CodBilet other = (CodBilet) obj;
        return this.codComplet.equals(other.codComplet);
    }

    @Override
    public int hashCode() {
        return codComplet.hashCode();
    }
}
