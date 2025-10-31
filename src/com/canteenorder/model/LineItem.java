package com.canteenorder.model;

/**
 * LineItem: one item in an order (name, quantity).
 * Unit prices are determined by the category strategy at runtime.
 */
public class LineItem {
    private String name;
    private int quantity;

    public LineItem(String name, int quantity) {
        this.name = name == null ? "" : name.trim();
        this.quantity = Math.max(1, quantity);
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return name + " x" + quantity;
    }
}
