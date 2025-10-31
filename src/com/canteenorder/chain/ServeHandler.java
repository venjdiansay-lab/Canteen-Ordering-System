package com.canteenorder.chain;

import com.canteenorder.model.OrderRequest;
import com.canteenorder.strategy.*;

/**
 * ServeHandler: executes category strategy to compute total and create serve note.
 */
public class ServeHandler extends Handler {
    @Override
    protected boolean process(OrderRequest req) {
        OrderStrategy strategy;
        switch (req.getCategory()) {
            case "DRINK":
                strategy = new DrinkStrategy();
                break;
            case "DESSERT":
                strategy = new DessertStrategy();
                break;
            case "MEAL":
            default:
                strategy = new MealStrategy();
        }
        double total = strategy.computeTotal(req);
        req.setTotalAmount(total);
        String note = strategy.prepareNote(req);
        req.setServeNote(note);
        System.out.println("[Service] " + note + " | TOTAL: ₱" + String.format("%.2f", total));
        return true;
    }
}
