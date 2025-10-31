package com.canteenorder.strategy;

import com.canteenorder.model.OrderRequest;

/**
 * Strategy interface for category-specific pricing and notes.
 */
public interface OrderStrategy {
    double computeTotal(OrderRequest req);
    String prepareNote(OrderRequest req);
}
