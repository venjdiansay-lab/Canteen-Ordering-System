package com.canteenorder.model;

import com.canteenorder.observer.Notifier;

import java.util.ArrayList;
import java.util.List;

/**
 * OrderRequest: carries order state across the chain.
 */
public class OrderRequest {
    private String customerName;
    private List<LineItem> items = new ArrayList<>();
    private String category;       // MEAL | DRINK | DESSERT
    private String orderNumber;
    private String assignedCashier;
    private double totalAmount;
    private String serveNote;
    private Notifier notifier;

    public OrderRequest(String customerName, String category) {
        this.customerName = customerName == null ? "" : customerName.trim();
        this.category = category == null ? "AUTO" : category.trim().toUpperCase();
    }

    public String getCustomerName() { return customerName; }
    public List<LineItem> getItems() { return items; }
    public String getCategory() { return category; }
    public String getOrderNumber() { return orderNumber; }
    public String getAssignedCashier() { return assignedCashier; }
    public double getTotalAmount() { return totalAmount; }
    public String getServeNote() { return serveNote; }
    public Notifier getNotifier() { return notifier; }

    public void addItem(LineItem it) { items.add(it); }
    public void setCategory(String category) { this.category = category; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public void setAssignedCashier(String assignedCashier) { this.assignedCashier = assignedCashier; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public void setServeNote(String serveNote) { this.serveNote = serveNote; }
    public void setNotifier(Notifier notifier) { this.notifier = notifier; }
}
