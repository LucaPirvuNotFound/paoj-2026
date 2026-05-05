package com.pao.laboratory09.exercise1;

import java.io.*;
import java.util.*;

public class Main {
    private static final String OUTPUT_FILE = "output/lab09_ex1.ser";

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // Citește N tranzacții
        int n = Integer.parseInt(sc.nextLine().trim());
        List<Tranzactie> tranzactii = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split(" ");
            int id = Integer.parseInt(parts[0]);
            double suma = Double.parseDouble(parts[1]);
            String data = parts[2];
            String contSursa = parts[3];
            String contDestinatie = parts[4];
            TipTranzactie tip = TipTranzactie.valueOf(parts[5]);

            Tranzactie t = new Tranzactie(id, suma, data, contSursa, contDestinatie, tip);
            // Setează note = "procesat" înainte de serializare
            t.setNote("procesat");
            tranzactii.add(t);
        }

        // Creează directorul output dacă nu există
        new File("output").mkdirs();

        // Serializează lista
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(OUTPUT_FILE))) {
            oos.writeObject(tranzactii);
        }

        // Deserializează lista
        List<Tranzactie> deserializate;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(OUTPUT_FILE))) {
            deserializate = (List<Tranzactie>) ois.readObject();
        }

        // Procesează comenzile până la EOF
        while (sc.hasNextLine()) {
            String linie = sc.nextLine().trim();
            if (linie.isEmpty()) continue;

            if (linie.equals("LIST")) {
                for (Tranzactie t : deserializate) {
                    System.out.println(t);
                }
            } else if (linie.startsWith("FILTER ")) {
                String prefix = linie.substring(7).trim();
                boolean gasit = false;
                for (Tranzactie t : deserializate) {
                    if (t.getData().startsWith(prefix)) {
                        System.out.println(t);
                        gasit = true;
                    }
                }
                if (!gasit) {
                    System.out.println("Niciun rezultat.");
                }
            } else if (linie.startsWith("NOTE ")) {
                int cautId = Integer.parseInt(linie.substring(5).trim());
                Tranzactie gasita = null;
                for (Tranzactie t : deserializate) {
                    if (t.getId() == cautId) {
                        gasita = t;
                        break;
                    }
                }
                if (gasita == null) {
                    System.out.println("NOTE[" + cautId + "]: not found");
                } else {
                    System.out.println("NOTE[" + cautId + "]: " + gasita.getNote());
                }
            }
        }
    }
}
