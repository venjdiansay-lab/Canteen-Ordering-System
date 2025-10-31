package com.canteenorder.observer;

import com.canteenorder.model.OrderRequest;

public class KitchenObserver implements CanteenObserver {
    private final String station; // e.g., "Hot Kitchen", "Drinks Bar", "Dessert Station"

    public KitchenObserver(String station) {
        this.station = station;
    }

    @Override
    public void onOrderEvent(OrderRequest req, String event) {
        System.out.println("[Notify-Kitchen] " + station + ": " + event
                + " | Cat: " + req.getCategory() + " | " + req.getOrderNumber() + " | " + req.getCustomerName());
    }
}
