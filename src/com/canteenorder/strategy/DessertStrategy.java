package com.canteenorder.strategy;

import com.canteenorder.model.LineItem;
import com.canteenorder.model.OrderRequest;

import java.util.HashMap;
import java.util.Map;

public class DessertStrategy implements OrderStrategy {

    private static final Map<String, Double> PRICE = new HashMap<>();
    static {
        PRICE.put("ice cream", 50.0);
        PRICE.put("cake", 70.0);
        PRICE.put("halo-halo", 65.0);
        PRICE.put("brownie", 45.0);
    }

    @Override
    public double computeTotal(OrderRequest req) {
        double total = 0.0;
        for (LineItem it : req.getItems()) {
            String key = it.getName().toLowerCase();
            double unit = PRICE.getOrDefault(key, 45.0);
            total += unit * it.getQuantity();
        }
        return total;
    }

    @Override
    public String prepareNote(OrderRequest req) {
        return "Prepared DESSERT order for " + req.getCustomerName() + " | Cashier: " + req.getAssignedCashier();
    }
}
