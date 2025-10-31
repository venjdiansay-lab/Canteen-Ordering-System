package com.canteenorder.util;

import java.time.LocalDate;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderNumberGenerator {
    private static final ConcurrentHashMap<String, AtomicInteger> counters = new ConcurrentHashMap<>();

    public static String next(String category) {
        String prefix;
        if ("DRINK".equalsIgnoreCase(category)) prefix = "DRK";
        else if ("DESSERT".equalsIgnoreCase(category)) prefix = "DES";
        else prefix = "MEA";
        AtomicInteger seq = counters.computeIfAbsent(prefix, k -> new AtomicInteger(0));
        int n = seq.incrementAndGet();
        return prefix + "-" + LocalDate.now() + "-" + String.format("%04d", n);
    }
}
