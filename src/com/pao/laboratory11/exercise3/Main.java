package com.pao.laboratory11.exercise3;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        List<Transaction> data = List.of(
                new Transaction(1,  new BigDecimal("500.00"), LocalDate.of(2024, 1, 10), "RO", "online"),
                new Transaction(2,  new BigDecimal("1200.50"), LocalDate.of(2024, 1, 15), "DE", "branch"),
                new Transaction(3,  new BigDecimal("300.00"), LocalDate.of(2024, 2,  5), "RO", "mobile"),
                new Transaction(4,  new BigDecimal("1200.50"), LocalDate.of(2024, 2,  8), "FR", "online"),
                new Transaction(5,  new BigDecimal("850.75"), LocalDate.of(2024, 3,  1), "DE", "mobile"),
                new Transaction(6,  new BigDecimal("200.00"), LocalDate.of(2024, 3, 12), "RO", "branch"),
                new Transaction(7,  new BigDecimal("950.00"), LocalDate.of(2024, 4,  3), "FR", "online"),
                new Transaction(8,  new BigDecimal("100.00"), LocalDate.of(2024, 4, 20), "UK", "mobile"),
                new Transaction(9,  new BigDecimal("750.00"), LocalDate.of(2024, 5,  7), "DE", "online"),
                new Transaction(10, new BigDecimal("500.00"), LocalDate.of(2024, 5, 22), "UK", "branch")
        );

        Snapshot snap = data.stream().collect(CustomCollectors.toSnapshot(5));

        System.out.println("=== Query 1: Top 5 transactions by amount ===\n");
        snap.getTopTransactions().forEach(System.out::println);

        System.out.println("=== Query 2: Transaction count by country (desc) ===\n");
        snap.getCountByCountry().entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .forEach(e -> System.out.printf("  %-4s -> %d transactions%n", e.getKey(), e.getValue()));

        System.out.println("=== Query 3: Channels ordered by count (asc) ===\n");
        snap.getCountByChannel().entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(e -> System.out.printf("  %-8s -> %d transactions%n", e.getKey(), e.getValue()));

        System.out.println("=== Query 4: Total amount by country (desc) ===\n");
        snap.getTotalAmountByCountry().entrySet().stream()
                .sorted(Map.Entry.<String, java.math.BigDecimal>comparingByValue(
                        Comparator.reverseOrder()))
                .forEach(e -> System.out.printf("  %-4s -> %s%n", e.getKey(), e.getValue()));

        System.out.println("=== Summary ===\n");
        System.out.println("Total amount across all transactions: " + snap.getTotalAmount());

        // verify immutability: attempts to mutate the snapshot collections must fail
        System.out.println("=== Immutability verification ===\n");
        try {
            snap.getCountByCountry().put("XX", 99L);
        } catch (UnsupportedOperationException ex) {
            System.out.println("UnsupportedOperationException caught - snapshot countByCountry is immutable (is gud tho)");
        }
        try {
            snap.getTopTransactions().clear();
        } catch (UnsupportedOperationException ex) {
            System.out.println("UnsupportedOperationException caught - snapshot topTransactions is immutable (is gud tho)");
        }
    }
}
