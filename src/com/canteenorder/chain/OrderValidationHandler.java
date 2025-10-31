package com.canteenorder.chain;

import com.canteenorder.model.OrderRequest;

/**
 * OrderValidationHandler: validates basic fields (name, items).
 */
public class OrderValidationHandler extends Handler {
    @Override
    protected boolean process(OrderRequest req) {
        if (req.getCustomerName() == null || req.getCustomerName().trim().isEmpty()) {
            System.out.println("[Validation] Missing customer name.");
            return false;
        }
        if (req.getItems() == null || req.getItems().isEmpty()) {
            System.out.println("[Validation] No items provided.");
            return false;
        }
        if (req.getCategory() == null || req.getCategory().trim().isEmpty() || "AUTO".equalsIgnoreCase(req.getCategory())) {
            // derive from first item if AUTO
            String cat = deriveCategory(req);
            req.setCategory(cat);
        }
        System.out.println("[Validation] OK | Category: " + req.getCategory());
        return true;
    }

    private String deriveCategory(OrderRequest req) {
        String n = req.getItems().get(0).getName().toLowerCase();
        if (n.contains("coke") || n.contains("water") || n.contains("juice")) return "DRINK";
        if (n.contains("ice") || n.contains("cake") || n.contains("dessert")) return "DESSERT";
        return "MEAL";
    }
}
