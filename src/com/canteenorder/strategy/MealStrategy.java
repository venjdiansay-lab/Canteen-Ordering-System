package com.canteenorder.strategy;

import com.canteenorder.model.LineItem;
import com.canteenorder.model.OrderRequest;

import java.util.HashMap;
import java.util.Map;

public class MealStrategy implements OrderStrategy {

    private static final Map<String, Double> PRICE = new HashMap<>();
    static {
        PRICE.put("fried chicken", 80.0);
        PRICE.put("burger", 60.0);
        PRICE.put("spaghetti", 70.0);
        PRICE.put("rice meal", 75.0);
    }

    @Override
    public double computeTotal(OrderRequest req) {
        double total = 0.0;
        for (LineItem it : req.getItems()) {
            String key = it.getName().toLowerCase();
            double unit = PRICE.getOrDefault(key, 75.0);
            total += unit * it.getQuantity();
        }
        return total;
    }

    @Override
    public String prepareNote(OrderRequest req) {
        return "Prepared MEAL order for " + req.getCustomerName() + " | Cashier: " + req.getAssignedCashier();
    }
}
