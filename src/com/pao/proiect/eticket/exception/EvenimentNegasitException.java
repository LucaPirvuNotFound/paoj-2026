package com.pao.proiect.eticket.exception;

// Exceptie pentru cand un eveniment nu este gasit in sistem
public class EvenimentNegasitException extends Exception {

    public EvenimentNegasitException(String mesaj) {
        super(mesaj);
    }

    public EvenimentNegasitException(int idEveniment) {
        super("Evenimentul cu id-ul " + idEveniment + " nu a fost gasit in sistem.");
    }
}
