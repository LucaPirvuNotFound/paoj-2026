package com.pao.laboratory03.collections;

import java.util.*;

/**
 * Exercițiul 1 — Colecții: HashMap și TreeMap
 *
 * Creează în acest main:
 *
 * PARTEA A — HashMap (frecvența cuvintelor)
 * 1. Declară un array de String-uri:
 *    String[] words = {"java", "python", "java", "c++", "python", "java", "rust", "c++", "go"};
 * 2. Creează un HashMap<String, Integer> care contorizează de câte ori apare fiecare cuvânt.
 *    - Parcurge array-ul și folosește put() + getOrDefault() pentru a incrementa contorul.
 * 3. Afișează map-ul.
 * 4. Verifică dacă există cheia "rust" cu containsKey().
 * 5. Afișează DOAR cheile (keySet()), apoi DOAR valorile (values()).
 * 6. Parcurge map-ul cu entrySet() și afișează "cheia -> valoarea" pentru fiecare intrare.
 *
 * PARTEA B — TreeMap (sortare automată)
 * 7. Creează un TreeMap<String, Integer> din același HashMap (constructor cu argument).
 * 8. Afișează TreeMap-ul — observă ordinea alfabetică a cheilor.
 * 9. Folosește firstKey() și lastKey() pentru a afișa prima și ultima cheie.
 *
 * PARTEA C — Map cu obiecte
 * 10. Creează un HashMap<String, List<String>> care asociază materii cu liste de studenți.
 *     Exemplu: "PAOJ" -> ["Ana", "Mihai", "Ion"], "BD" -> ["Ana", "Elena"]
 * 11. Afișează toți studenții de la materia "PAOJ".
 * 12. Adaugă un student nou la "BD" și afișează lista actualizată.
 *
 * Output așteptat (orientativ — ordinea HashMap poate varia):
 *
 * === PARTEA A: HashMap — frecvența cuvintelor ===
 * Frecvență: {python=2, c++=2, java=3, rust=1, go=1}
 * Conține 'rust'? true
 * Chei: [python, c++, java, rust, go]
 * Valori: [2, 2, 3, 1, 1]
 * python -> 2
 * c++ -> 2
 * java -> 3
 * rust -> 1
 * go -> 1
 *
 * === PARTEA B: TreeMap — sortare automată ===
 * Sortat: {c++=2, go=1, java=3, python=2, rust=1}
 * Prima cheie: c++
 * Ultima cheie: rust
 *
 * === PARTEA C: Map cu obiecte ===
 * Studenți la PAOJ: [Ana, Mihai, Ion]
 * Studenți la BD (actualizat): [Ana, Elena, George]
 */
public class Main {
    public static void main(String[] args) {
        // TODO: implementează cele 3 părți de mai sus
        String[] words = {"java", "python", "java", "c++", "python", "java", "rust", "c++", "go"};
        Map<String, Integer> frec = new HashMap<>();
        for (String cuv : words) {
            int frecventa = frec.getOrDefault(cuv, 0);
//            frecventa++;
            frec.put(cuv, frecventa + 1);
        }
        System.out.println("Map-ul cerut: \n" + frec);

        if(frec.containsKey("rust")) {
            System.out.println("Exista cheia rust");
        }
        else {
            System.out.println("Noob, nu exista rust");
        }
        System.out.println("Cheile din frec: " + frec.keySet());
        System.out.println("Valorile din frec: " + frec.values());

        System.out.println("Parcurgere cu entry set: ");
        for (Map.Entry<String, Integer> entry : frec.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        TreeMap<String, Integer> sorted_frec = new TreeMap<>(frec);

        System.out.println("Tree-ul facut din hashmap: \n" + sorted_frec);
        System.out.println("Prima cheie: " + sorted_frec.firstKey() + "\nUltima cheie: " + sorted_frec.lastKey());

        Map<String, List<String>> materii = new HashMap<>();
        materii.put("PAOJ", new ArrayList<>(Arrays.asList("Lorena", "Luca", "Barbu")));

        System.out.println("PAOJ:\n" + materii.get("PAOJ"));
        materii.put("AA(alcohoolics anonimous)", new ArrayList<>(Arrays.asList("Barbu", "Claudiu", "Rabu")));
        materii.get("AA(alcohoolics anonimous)").add("Ionut");

        System.out.println("AA(actualizat):\n" + materii.get("AA(alcohoolics anonimous)"));
    }
}

