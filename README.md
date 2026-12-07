# Warehouse & Product Inventory Management System (SIW 1)

A console-based Java application developed as an Independent Study Work (SIW 1) for the Object-Oriented Programming course at Ala-Too International University (2nd-year Cybersecurity student). It models an e-commerce product catalog, shopping cart, FIFO order queue, and role-based admin panel.

## Key Features
- **OOP Design (12 classes):** Abstract `Product` base class with `Electronics`, `FoodItem`, and `Clothing` subclasses, composition with `ProductDetails`, aggregation with `Supplier`, interfaces (`Taxable`, `Discountable`), `PriceComparator`, and `InvoiceGenerator`.
- **Java Collections Framework (JCF):** Uses `ArrayList` for catalog listing and sorting, `HashSet` for duplicate prevention (`equals()` and `hashCode()`), `HashMap` for ID lookup and category grouping, `ArrayDeque` for FIFO order processing (`poll()`), and `HashMap<Product, Integer>` for shopping cart tracking.
- **Persistence & Admin Access:** Loads and saves inventory state via `products.txt` and provides a restricted admin panel (`admin` / `admin123`) for warehouse audits, stock updates, product management, and order processing.

## Repository Contents
- `src/` — 12 Java source files (`Main.java`, `ProductService.java`, models, interfaces, comparator, and invoice generator).
- `products.txt` — Flat file used for persistent inventory storage.

## How to Run & Verify
1. Open the project in an IDE and run `Main.java`.
2. Browse the catalog across `Electronics`, `Food & Beverage`, and `Apparel` with calculated prices.
3. Add an item (`A-301`) to the shopping cart, place an order, and process it from the admin menu to generate an `INVOICE`.
4. Verify state persistence through `products.txt`.

## Learning Takeaways
- Practiced core OOP relationships, interfaces, and collection types in a single console application.
- Keeping the cart, FIFO order queue, and warehouse stock synchronized across actions required careful testing and step-by-step debugging.
```[span_0](start_span)[span_0](end_span)

---
