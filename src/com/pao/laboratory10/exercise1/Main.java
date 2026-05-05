package com.pao.laboratory10.exercise1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Tranzactie> coada = new LinkedList<>();

        while (sc.hasNextLine()) {
            String linie = sc.nextLine().trim();
            if (linie.isEmpty()) continue;

            if (linie.startsWith("ENQUEUE ")) {
                String[] p = linie.split(" ");
                int id = Integer.parseInt(p[1]);
                double suma = Double.parseDouble(p[2]);
                String data = p[3];
                TipTranzactie tip = TipTranzactie.valueOf(p[4]);
                coada.addLast(new Tranzactie(id, suma, data, tip));

            } else if (linie.equals("DEQUEUE")) {
                if (coada.isEmpty()) {
                    System.out.println("Coada goala.");
                } else {
                    System.out.println("Procesat: " + coada.removeFirst());
                }

            } else if (linie.startsWith("PUSH ")) {
                String[] p = linie.split(" ");
                int id = Integer.parseInt(p[1]);
                double suma = Double.parseDouble(p[2]);
                String data = p[3];
                TipTranzactie tip = TipTranzactie.valueOf(p[4]);
                coada.addFirst(new Tranzactie(id, suma, data, tip));

            } else if (linie.equals("POP")) {
                if (coada.isEmpty()) {
                    System.out.println("Coada goala.");
                } else {
                    System.out.println("Extras: " + coada.removeFirst());
                }

            } else if (linie.equals("REMOVE_DEBIT")) {
                int count = 0;
                Iterator<Tranzactie> itr = coada.iterator();
                while (itr.hasNext()) {
                    Tranzactie t = itr.next();
                    if (t.getTip() == TipTranzactie.DEBIT) {
                        itr.remove();
                        count++;
                    }
                }
                System.out.println("Eliminat " + count + " tranzactii DEBIT.");

            } else if (linie.startsWith("REMOVE_BELOW ")) {
                double threshold = Double.parseDouble(linie.substring(13).trim());
                int count = 0;
                Iterator<Tranzactie> itr = coada.iterator();
                while (itr.hasNext()) {
                    Tranzactie t = itr.next();
                    if (t.getSuma() < threshold) {
                        itr.remove();
                        count++;
                    }
                }
                System.out.printf("Eliminat %d tranzactii sub %.2f RON.%n", count, threshold);

            } else if (linie.equals("PRINT")) {
                for (Tranzactie t : coada) {
                    System.out.println(t);
                }

            } else if (linie.equals("SIZE")) {
                System.out.println("Dimensiune coada: " + coada.size());
            }
        }
    }
}