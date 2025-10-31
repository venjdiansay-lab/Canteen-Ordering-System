package com.canteenorder.observer;

import com.canteenorder.model.OrderRequest;

public class CashierObserver implements CanteenObserver {
    private final String name;
    private final String category;

    public CashierObserver(String name, String category) {
        this.name = name;
        this.category = category;
    }

    @Override
    public void onOrderEvent(OrderRequest req, String event) {
        if (category.equalsIgnoreCase(req.getCategory())) {
            System.out.println("[Notify-Cashier] " + name + " (" + category + "): " + event
                    + " | " + req.getOrderNumber() + " | " + req.getCustomerName());
        }
    }
}
