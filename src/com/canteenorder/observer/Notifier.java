package com.canteenorder.observer;

import com.canteenorder.model.OrderRequest;

import java.util.ArrayList;
import java.util.List;

public class Notifier {
    private final List<CanteenObserver> observers = new ArrayList<>();

    public void subscribe(CanteenObserver o) { observers.add(o); }
    public void unsubscribe(CanteenObserver o) { observers.remove(o); }

    public void broadcast(OrderRequest req, String event) {
        for (CanteenObserver o : observers) {
            o.onOrderEvent(req, event);
        }
    }
}
