package com.pao.laboratory09.exercise2;

import com.pao.laboratory09.exercise1.TipTranzactie;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;

public class Main {
    private static final String OUTPUT_FILE = "output/lab09_ex2.bin";
    private static final int RECORD_SIZE = 32;

    // Status encoding
    private static final byte PENDING = 0;
    private static final byte PROCESSED = 1;
    private static final byte REJECTED = 2;

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // Citeste N tranzactii
        int n = Integer.parseInt(sc.nextLine().trim());

        // Store raw data for writing
        int[] ids = new int[n];
        double[] sume = new double[n];
        String[] date = new String[n];
        byte[] tipuri = new byte[n];

        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().trim().split(" ");
            ids[i] = Integer.parseInt(parts[0]);
            sume[i] = Double.parseDouble(parts[1]);
            date[i] = parts[2];
            tipuri[i] = parts[3].equals("CREDIT") ? (byte) 0 : (byte) 1;
        }

        // Creeaza directorul output daca nu exista
        new File("output").mkdirs();

        // Scrie inregistrarile binare cu DataOutputStream
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(OUTPUT_FILE))) {
            for (int i = 0; i < n; i++) {
                // bytes 0-3: id (int, little-endian)
                byte[] idBytes = ByteBuffer.allocate(4)
                        .order(ByteOrder.LITTLE_ENDIAN).putInt(ids[i]).array();
                dos.write(idBytes);

                // bytes 4-11: suma (double, little-endian)
                byte[] sumaBytes = ByteBuffer.allocate(8)
                        .order(ByteOrder.LITTLE_ENDIAN).putDouble(sume[i]).array();
                dos.write(sumaBytes);

                // bytes 12-21: data (10 chars ASCII, paddat cu spatii la dreapta)
                byte[] dataBytes = new byte[10];
                Arrays.fill(dataBytes, (byte) ' ');
                byte[] src = date[i].getBytes("ASCII");
                System.arraycopy(src, 0, dataBytes, 0, Math.min(src.length, 10));
                dos.write(dataBytes);

                // byte 22: tip (0=CREDIT, 1=DEBIT)
                dos.write(tipuri[i]);

                // byte 23: status (0=PENDING by default)
                dos.write(PENDING);

                // bytes 24-31: padding (zerouri)
                dos.write(new byte[8]);
            }
        }

        // Proceseaza comenzile cu RandomAccessFile
        try (RandomAccessFile raf = new RandomAccessFile(OUTPUT_FILE, "rw")) {
            while (sc.hasNextLine()) {
                String linie = sc.nextLine().trim();
                if (linie.isEmpty()) continue;

                if (linie.startsWith("READ ")) {
                    int idx = Integer.parseInt(linie.substring(5).trim());
                    System.out.println(readRecord(raf, idx));

                } else if (linie.startsWith("UPDATE ")) {
                    // UPDATE idx STATUS
                    String[] parts = linie.split(" ");
                    int idx = Integer.parseInt(parts[1]);
                    String statusStr = parts[2];
                    byte statusByte = statusToByte(statusStr);

                    // Actualizeaza doar octetul de status (offset 23 in inregistrare)
                    raf.seek((long) idx * RECORD_SIZE + 23);
                    raf.write(statusByte);

                    System.out.println("Updated [" + idx + "]: " + statusStr);

                } else if (linie.equals("PRINT_ALL")) {
                    long totalRecords = raf.length() / RECORD_SIZE;
                    for (int i = 0; i < totalRecords; i++) {
                        System.out.println(readRecord(raf, i));
                    }
                }
            }
        }
    }

    // Citeste o inregistrare de la indexul dat si returneaza string-ul formatat
    private static String readRecord(RandomAccessFile raf, int idx) throws IOException {
        raf.seek((long) idx * RECORD_SIZE);
        byte[] buf = new byte[RECORD_SIZE];
        raf.readFully(buf);

        ByteBuffer bb = ByteBuffer.wrap(buf).order(ByteOrder.LITTLE_ENDIAN);

        // bytes 0-3: id
        int id = bb.getInt();

        // bytes 4-11: suma
        double suma = bb.getDouble();

        // bytes 12-21: data (10 bytes ASCII, trim spatii)
        byte[] dataBytes = new byte[10];
        bb.get(dataBytes);
        String data = new String(dataBytes, "ASCII").trim();

        // byte 22: tip
        byte tipByte = bb.get();
        String tip = (tipByte == 0) ? "CREDIT" : "DEBIT";

        // byte 23: status
        byte statusByte = bb.get();
        String status = byteToStatus(statusByte);

        return String.format("[%d] id=%d data=%s tip=%s suma=%.2f RON status=%s",
                idx, id, data, tip, suma, status);
    }

    private static byte statusToByte(String status) {
        switch (status) {
            case "PROCESSED": return PROCESSED;
            case "REJECTED":  return REJECTED;
            default:          return PENDING;
        }
    }

    private static String byteToStatus(byte b) {
        switch (b) {
            case PROCESSED: return "PROCESSED";
            case REJECTED:  return "REJECTED";
            default:        return "PENDING";
        }
    }
}