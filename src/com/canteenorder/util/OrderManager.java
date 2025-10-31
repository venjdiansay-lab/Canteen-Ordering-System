package com.canteenorder.util;

import com.canteenorder.model.OrderRequest;

import java.util.*;

public class OrderManager {
    private static final OrderManager INSTANCE = new OrderManager();

    private final Map<String, Deque<OrderRequest>> queues = new HashMap<>();
    private final Map<String, List<String>> cashiers = new HashMap<>();
    private final Map<String, Integer> rrIndex = new HashMap<>();

    private OrderManager() {
        queues.put("MEAL", new ArrayDeque<>());
        queues.put("DRINK", new ArrayDeque<>());
        queues.put("DESSERT", new ArrayDeque<>());

        cashiers.put("MEAL", new ArrayList<>(Arrays.asList("Maria", "Jose")));
        cashiers.put("DRINK", new ArrayList<>(Collections.singletonList("Liza")));
        cashiers.put("DESSERT", new ArrayList<>(Collections.singletonList("Ana")));

        rrIndex.put("MEAL", 0);
        rrIndex.put("DRINK", 0);
        rrIndex.put("DESSERT", 0);
    }

    public static OrderManager getInstance() { return INSTANCE; }

    public void enqueue(String category, OrderRequest req) {
        Deque<OrderRequest> q = queues.get(category);
        if (q == null) {
            q = new ArrayDeque<>();
            queues.put(category, q);
        }
        q.addLast(req);
    }

    public OrderRequest dequeue(String category) {
        Deque<OrderRequest> q = queues.get(category);
        if (q == null) return null;
        return q.pollFirst();
    }

    public List<OrderRequest> snapshot(String category) {
        Deque<OrderRequest> q = queues.get(category);
        if (q == null) return Collections.emptyList();
        return new ArrayList<>(q);
    }

    public String assignCashier(String category) {
        List<String> roster = cashiers.get(category);
        if (roster == null || roster.isEmpty()) return "Cashier On-Duty";
        int idx = rrIndex.compute(category, (k, v) -> v == null ? 0 : (v + 1) % roster.size());
        return roster.get(idx);
    }
}
