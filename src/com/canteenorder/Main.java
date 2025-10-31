package com.canteenorder;

import com.canteenorder.chain.*;
import com.canteenorder.model.LineItem;
import com.canteenorder.model.OrderRequest;
import com.canteenorder.observer.*;
import com.canteenorder.util.OrderManager;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Handler placeFlow = new OrderValidationHandler()
            .setNext(new QueueHandler())
            .setNext(new CashierAssignmentHandler());

    private static final Handler serveFlow = new ServeHandler();

    private static final Notifier notifier = new Notifier();

    public static void main(String[] args) {
        // Observers
        notifier.subscribe(new CashierObserver("Maria", "MEAL"));
        notifier.subscribe(new CashierObserver("Jose", "MEAL"));
        notifier.subscribe(new CashierObserver("Liza", "DRINK"));
        notifier.subscribe(new CashierObserver("Ana", "DESSERT"));
        notifier.subscribe(new KitchenObserver("Hot Kitchen"));
        notifier.subscribe(new KitchenObserver("Drinks Bar"));
        notifier.subscribe(new KitchenObserver("Dessert Station"));

        System.out.println("=== Canteen Ordering System ===");
        System.out.println("1) Place New Order");
        System.out.println("2) Serve Next Order");
        System.out.println("3) View All Queues");
        System.out.println("4) Exit");

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nSelect option [1-4]: ");
                String opt = sc.nextLine().trim();

                switch (opt) {
                    case "1":
                        placeOrder(sc);
                        break;
                    case "2":
                        serveNext(sc);
                        break;
                    case "3":
                        showQueues();
                        break;
                    case "4":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
        }
    }

    private static void placeOrder(Scanner sc) {
        System.out.print("Customer name: ");
        String name = sc.nextLine();

        System.out.print("Category [MEAL/DRINK/DESSERT/AUTO]: ");
        String cat = sc.nextLine().trim();
        if (cat.isEmpty()) {
            cat = "AUTO";
        }

        OrderRequest req = new OrderRequest(name, cat);
        req.setNotifier(notifier);

        System.out.println("Enter items one per line in format '<name> x<qty>' (blank line to finish).");
        while (true) {
            System.out.print("Item: ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                break;
            }
            String[] parts = line.split("x");
            String iname = parts[0].trim();
            int qty = 1;
            if (parts.length > 1) {
                try {
                    qty = Integer.parseInt(parts[1].trim());
                } catch (Exception ignored) {
                }
            }
            req.addItem(new LineItem(iname, qty));
        }

        placeFlow.handle(req);
        if (req.getNotifier() != null) {
            req.getNotifier().broadcast(req, "Order queued");
        }

        System.out.println("[RESULT] Ticket: " + req.getOrderNumber()
                + " | Category: " + req.getCategory()
                + " | Cashier: " + req.getAssignedCashier()
                + " | Items: " + req.getItems().size());
    }

    private static void serveNext(Scanner sc) {
        System.out.print("Serve which category [MEAL/DRINK/DESSERT]: ");
        String cat = sc.nextLine().trim().toUpperCase();
        if (!(cat.equals("MEAL") || cat.equals("DRINK") || cat.equals("DESSERT"))) {
            System.out.println("Unknown category.");
            return;
        }
        OrderRequest next = OrderManager.getInstance().dequeue(cat);
        if (next == null) {
            System.out.println("No orders in " + cat + " queue.");
            return;
        }

        serveFlow.handle(next);
        if (next.getNotifier() != null) {
            next.getNotifier().broadcast(next, "Order served");
        }

        System.out.println("[SERVED] " + next.getCustomerName()
                + " | " + next.getServeNote()
                + " | TOTAL: ₱" + String.format("%.2f", next.getTotalAmount()));
    }

    private static void showQueues() {
        showQueue("MEAL");
        showQueue("DRINK");
        showQueue("DESSERT");
    }

    private static void showQueue(String cat) {
        List<OrderRequest> list = OrderManager.getInstance().snapshot(cat);
        System.out.println("\n-- " + cat + " QUEUE (" + list.size() + ") --");
        int i = 1;
        for (OrderRequest r : list) {
            System.out.println((i++) + ". " + r.getOrderNumber() + " - " + r.getCustomerName() + " [" + r.getItems().size() + " items]");
        }
        if (list.isEmpty()) {
            System.out.println("(empty)");
        }
    }
}
