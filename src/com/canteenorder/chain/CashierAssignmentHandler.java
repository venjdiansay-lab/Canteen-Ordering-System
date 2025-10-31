package com.canteenorder.chain;

import com.canteenorder.model.OrderRequest;
import com.canteenorder.util.OrderManager;

/**
 * CashierAssignmentHandler: round-robin cashier per category.
 */
public class CashierAssignmentHandler extends Handler {
    @Override
    protected boolean process(OrderRequest req) {
        String cashier = OrderManager.getInstance().assignCashier(req.getCategory());
        req.setAssignedCashier(cashier);
        System.out.println("[Assignment] Cashier: " + cashier + " | Category: " + req.getCategory());
        return true;
    }
}
