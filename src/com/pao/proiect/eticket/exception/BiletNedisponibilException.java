package com.pao.proiect.eticket.exception;

// Exceptie pentru cand nu mai exista bilete disponibile pentru un eveniment
public class BiletNedisponibilException extends Exception {

    public BiletNedisponibilException(String mesaj) {
        super(mesaj);
    }

    public BiletNedisponibilException(String eveniment, int capacitate) {
        super("Nu mai sunt bilete disponibile pentru evenimentul '" + eveniment + "'. Capacitate maxima: " + capacitate);
    }
}
