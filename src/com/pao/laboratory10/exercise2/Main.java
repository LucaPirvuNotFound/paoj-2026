package com.pao.laboratory10.exercise2;

import com.pao.laboratory10.exercise1.Tranzactie;
import com.pao.laboratory10.exercise1.TipTranzactie;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Citeste N tranzactii (cu posibile duplicate de id)
        int n = Integer.parseInt(sc.nextLine().trim());
        List<Tranzactie> lista = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] p = sc.nextLine().trim().split(" ");
            int id = Integer.parseInt(p[0]);
            double suma = Double.parseDouble(p[1]);
            String data = p[2];
            TipTranzactie tip = TipTranzactie.valueOf(p[3]);
            lista.add(new Tranzactie(id, suma, data, tip));
        }

        Comparator<Tranzactie> bySuma = Comparator.comparingDouble(Tranzactie::getSuma);

        // 2. Proceseaza comenzile
        while (sc.hasNextLine()) {
            String linie = sc.nextLine().trim();
            if (linie.isEmpty()) continue;

            if (linie.equals("UNIQUE_IDS")) {
                LinkedHashSet<Integer> ids = new LinkedHashSet<>();
                for (Tranzactie t : lista) {
                    ids.add(t.getId());
                }
                System.out.println("IDs unice (" + ids.size() + "): " + ids);

            } else if (linie.equals("MONTHLY_REPORT")) {
                TreeMap<String, double[]> raport = new TreeMap<>();
                for (Tranzactie t : lista) {
                    String luna = t.getData().substring(0, 7);
                    raport.putIfAbsent(luna, new double[]{0.0, 0.0});
                    double[] sume = raport.get(luna);
                    if (t.getTip() == TipTranzactie.CREDIT) {
                        sume[0] += t.getSuma();
                    } else {
                        sume[1] += t.getSuma();
                    }
                }
                for (Map.Entry<String, double[]> entry : raport.entrySet()) {
                    double[] sume = entry.getValue();
                    System.out.printf("%s: CREDIT %.2f RON, DEBIT %.2f RON%n",
                            entry.getKey(), sume[0], sume[1]);
                }

            } else if (linie.startsWith("TOP ")) {
                int k = Integer.parseInt(linie.substring(4).trim());
                List<Tranzactie> copie = new ArrayList<>(lista);
                copie.sort(bySuma.reversed());
                System.out.println("Top " + k + ":");
                for (int i = 0; i < k && i < copie.size(); i++) {
                    System.out.println(copie.get(i));
                }

            } else if (linie.equals("SORT_ASC")) {
                lista.sort(bySuma);
                for (Tranzactie t : lista) {
                    System.out.println(t);
                }

            } else if (linie.equals("SORT_DESC")) {
                lista.sort(bySuma.reversed());
                for (Tranzactie t : lista) {
                    System.out.println(t);
                }

            } else if (linie.equals("REVERSE")) {
                Collections.reverse(lista);
                for (Tranzactie t : lista) {
                    System.out.println(t);
                }

            } else if (linie.equals("MIN_MAX")) {
                Tranzactie min = Collections.min(lista, bySuma);
                Tranzactie max = Collections.max(lista, bySuma);
                System.out.println("MIN: " + min);
                System.out.println("MAX: " + max);

            } else if (linie.equals("CME_DEMO")) {
                try {
                    for (Tranzactie t : lista) {
                        lista.remove(t);
                    }
                } catch (ConcurrentModificationException e) {
                    System.out.println("ConcurrentModificationException prins: modificare in iteratie detectata.");
                }
            }
        }
    }
}