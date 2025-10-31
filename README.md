# Canteen Ordering System

Java console application with **separate queues** for:
- MEAL
- DRINK
- DESSERT

## Patterns
- Chain of Responsibility: Validate → Queue → Cashier Assignment → Serve
- Strategy: Category pricing and preparation notes (Meal, Drink, Dessert)
- Observer: Cashiers and kitchen stations are notified on "Order queued" and "Order served"
- Singleton: OrderManager holds queues and cashier rosters
- Utility: OrderNumberGenerator

## Requirements
- Java 17+

## Run (no build tool)
From the project root (where `src/` lives):

```bash
# Compile
javac -d out $(find src -name "*.java")

# Run
java -cp out com.canteenorder.Main
```

## Demo
Place order:
```
Customer name: Ana Cruz
Category [MEAL/DRINK/DESSERT/AUTO]: AUTO
Enter items one per line in format '<name> x<qty>' (blank line to finish).
Item: Fried Chicken x2
Item: Rice Meal x1
Item: 
[Validation] OK | Category: MEAL
[Queue] Enqueued Ana Cruz → MEAL | Ticket: MEA-YYYY-MM-DD-0001
[Assignment] Cashier: Maria | Category: MEAL
[Notify-Cashier] Maria (MEAL): Order queued | MEA-YYYY-MM-DD-0001 | Ana Cruz
[Notify-Kitchen] Hot Kitchen: Order queued | Cat: MEAL | MEA-... | Ana Cruz
[RESULT] Ticket: MEA-YYYY-MM-DD-0001 | Category: MEAL | Cashier: Maria | Items: 2
```

Serve order:
```
Serve which category [MEAL/DRINK/DESSERT]: MEAL
[Service] Prepared MEAL order for Ana Cruz | Cashier: Maria | TOTAL: ₱230.00
[Notify-Cashier] Maria (MEAL): Order served | MEA-YYYY-MM-DD-0001 | Ana Cruz
[Notify-Kitchen] Hot Kitchen: Order served | Cat: MEAL | MEA-... | Ana Cruz
[SERVED] Ana Cruz | Prepared MEAL order for Ana Cruz | Cashier: Maria | TOTAL: ₱230.00
```
