package com.pao.proiect.eticket.model;

import java.util.ArrayList;
import java.util.List;

// Clientul care cumpara bilete la evenimente
public class Client extends Persoana implements Comparable<Client> {

    private List<Bilet> bileteAchizitionate;

    public Client(int id, String nume, String email, String telefon) {
        super(id, nume, email, telefon);
        this.bileteAchizitionate = new ArrayList<>();
    }

    @Override
    public String getRol() {
        return "Client";
    }

    public List<Bilet> getBileteAchizitionate() {
        return bileteAchizitionate;
    }

    // Adauga un bilet in lista clientului
    public void adaugaBilet(Bilet bilet) {
        bileteAchizitionate.add(bilet);
    }

    // Returneaza numarul total de bilete cumparate
    public int getNrBileteCumparate() {
        return bileteAchizitionate.size();
    }

    // Sortare dupa nume (alfabetic)
    @Override
    public int compareTo(Client other) {
        return this.getNume().compareTo(other.getNume());
    }

    @Override
    public String toString() {
        return super.toString() + ", bilete_cumparate=" + bileteAchizitionate.size();
    }
}
