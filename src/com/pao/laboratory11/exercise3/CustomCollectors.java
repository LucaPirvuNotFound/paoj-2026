package com.pao.laboratory11.exercise3;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collector;

public final class CustomCollectors {

    private CustomCollectors() {}

    /**
     * Returns a Collector that aggregates Transaction objects into an immutable Snapshot.
     * The topN parameter controls how many highest-value transactions are kept.
     */
    public static Collector<Transaction, ?, Snapshot> toSnapshot(int topN) {

        // Agg is the mutable accumulator used only during collection
        class Agg {
            // count of transactions per country
            final Map<String, Long> countByCountry = new HashMap<>();
            // count of transactions per channel
            final Map<String, Long> countByChannel = new HashMap<>();
            // sum of amounts per country
            final Map<String, BigDecimal> amountByCountry = new HashMap<>();
            // running total of all amounts
            BigDecimal total = BigDecimal.ZERO;
            // all transactions kept temporarily to compute topN in finisher
            final List<Transaction> all = new ArrayList<>();

            void accumulate(Transaction tx) {
                countByCountry.merge(tx.getCountry(), 1L, Long::sum);
                countByChannel.merge(tx.getChannel(), 1L, Long::sum);
                amountByCountry.merge(tx.getCountry(), tx.getAmount(), BigDecimal::add);
                total = total.add(tx.getAmount());
                all.add(tx);
            }

            // combine is called only for parallel streams; merge right into left
            Agg combine(Agg other) {
                other.countByCountry.forEach((k, v) -> countByCountry.merge(k, v, Long::sum));
                other.countByChannel.forEach((k, v) -> countByChannel.merge(k, v, Long::sum));
                other.amountByCountry.forEach((k, v) -> amountByCountry.merge(k, v, BigDecimal::add));
                total = total.add(other.total);
                all.addAll(other.all);
                return this;
            }

            Snapshot finish() {
                // sort descending by amount; use id as tie-breaker for stable ordering
                List<Transaction> top = all.stream()
                        .sorted(Comparator
                                .comparing(Transaction::getAmount).reversed()
                                .thenComparingInt(Transaction::getId))
                        .limit(topN)
                        .toList();
                return new Snapshot(countByCountry, countByChannel, amountByCountry, total, top);
            }
        }

        return Collector.of(
                Agg::new,
                Agg::accumulate,
                Agg::combine,
                Agg::finish,
                // UNORDERED is safe because the aggregations do not depend on stream order
                Collector.Characteristics.UNORDERED
        );
    }
}