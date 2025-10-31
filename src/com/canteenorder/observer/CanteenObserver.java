package com.canteenorder.observer;

import com.canteenorder.model.OrderRequest;

public interface CanteenObserver {
    void onOrderEvent(OrderRequest req, String event);
}
