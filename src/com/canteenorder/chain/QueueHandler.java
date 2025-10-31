package com.canteenorder.chain;

import com.canteenorder.model.OrderRequest;
import com.canteenorder.util.OrderManager;
import com.canteenorder.util.OrderNumberGenerator;

/**
 * QueueHandler: assigns order number and enqueues to category queue.
 */
public class QueueHandler extends Handler {
    @Override
    protected boolean process(OrderRequest req) {
        String cat = req.getCategory();
        if (cat == null || cat.isBlank()) cat = "MEAL";
        String ticket = OrderNumberGenerator.next(cat);
        req.setOrderNumber(ticket);

        OrderManager.getInstance().enqueue(cat, req);
        System.out.println("[Queue] Enqueued " + req.getCustomerName() + " → " + cat + " | Ticket: " + ticket);
        return true;
    }
}
