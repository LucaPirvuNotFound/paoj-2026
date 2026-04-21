package com.pao.laboratory08.exercise2;

import com.pao.laboratory08.exercise1.Adresa;
import com.pao.laboratory08.exercise1.Student;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final String FILE_PATH = "src/com/pao/laboratory08/tests/studenti.txt";

    public static void main(String[] args) throws Exception {
        List<Student> studenti = new ArrayList<>();

        // Citesc fisierul folosind try-with-resources
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String nume = parts[0].trim();
                    int varsta = Integer.parseInt(parts[1].trim());
                    String oras = parts[2].trim();
                    String strada = parts[3].trim();

                    Adresa adresa = new Adresa(oras, strada);
                    Student student = new Student(nume, varsta, adresa);

                    studenti.add(student);
                }
            }
        } catch (Exception e) {
            System.out.println("Eroare la citirea fisierului: " + e.getMessage());
            return;
        }


        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLine()) {
            return;
        }
        int prag = Integer.parseInt(scanner.nextLine());
        List<Student> studenti_filtrati = studenti.stream()
                .filter(student -> student.getVarsta() >= prag)
                .toList();
        BufferedWriter bw = new BufferedWriter(new FileWriter("rezultate.txt"));

        for (Student s : studenti_filtrati) {
            bw.write(s + "\n");
        }

        System.out.println("Filtru: varsta >= " + prag);
        System.out.println("Rezultate: " + studenti_filtrati.size() + "studenti\n");
        for(Student s : studenti_filtrati) {
            System.out.println(s);
        }
        System.out.println("\nScris in: rezultate.txt");

        // TODO: Implementează conform Readme.md
        //
        // 1. Citește studenții din FILE_PATH cu BufferedReader
        // 2. Citește pragul de vârstă din stdin cu Scanner
        // 3. Filtrează studenții cu varsta >= prag
        // 4. Scrie filtrații în "rezultate.txt" cu BufferedWriter
        // 5. Afișează sumarul la consolă

//        System.out.println("TODO: implementează exercițiul 2");

    }
}

