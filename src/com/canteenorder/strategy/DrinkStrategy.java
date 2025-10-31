package com.canteenorder.strategy;

import com.canteenorder.model.LineItem;
import com.canteenorder.model.OrderRequest;

import java.util.HashMap;
import java.util.Map;

public class DrinkStrategy implements OrderStrategy {

    private static final Map<String, Double> PRICE = new HashMap<>();
    static {
        PRICE.put("coke", 30.0);
        PRICE.put("water", 20.0);
        PRICE.put("juice", 35.0);
        PRICE.put("iced tea", 32.0);
    }

    @Override
    public double computeTotal(OrderRequest req) {
        double total = 0.0;
        for (LineItem it : req.getItems()) {
            String key = it.getName().toLowerCase();
            double unit = PRICE.getOrDefault(key, 25.0);
            total += unit * it.getQuantity();
        }
        return total;
    }

    @Override
    public String prepareNote(OrderRequest req) {
        return "Prepared DRINK order for " + req.getCustomerName() + " | Cashier: " + req.getAssignedCashier();
    }
}
