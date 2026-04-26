package com.pao.proiect.eticket.exception;

// Exceptie pentru cand un client nu este gasit in sistem
public class ClientNegasitException extends Exception {

    public ClientNegasitException(String mesaj) {
        super(mesaj);
    }

    public ClientNegasitException(int idClient) {
        super("Clientul cu id-ul " + idClient + " nu a fost gasit in sistem.");
    }
}
