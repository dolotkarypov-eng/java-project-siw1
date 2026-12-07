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

### 2. Assignment #8 — JDBC & H2 Relational Database Integration (`JDBC-code`)

```markdown
# JDBC & H2 Relational Database Integration (Assignment #8)

An academic Java project for the Object-Oriented Programming course at Ala-Too International University (2nd-year Cybersecurity student). It replaces flat-file storage (`products.txt`) with an H2 relational database integrated via JDBC.

## Key Features
- **Database & Schema:** Connects to an H2 database (`siw1.mv.db` with `AUTO_SERVER=TRUE`) via `DriverManager`, automatically creates the `products` table (`CREATE TABLE IF NOT EXISTS`), and seeds initial records when empty.
- **CRUD & Safe Queries:** Implements `addProduct`, `loadFromDatabase` / `getAllProducts`, `updateStock`, and `deleteProductById` using `PreparedStatement` and `try-with-resources`.
- **SQL Aggregates:** Runs aggregate queries (`COUNT(*)`, `SUM(quantity)`, `SUM(price * quantity)`, `AVG(price)`, `MIN(price)`, `MAX(price)`) in the admin warehouse audit.

## How to Run & Verify
1. Run the Java application and verify automatic table creation and initial seeding.
2. Test adding items (such as `D-007` and `T-557`), updating stock quantities, and inspecting rows in the `PRODUCTS` table.
3. Check the warehouse summary statistics in the administrative control panel.

## Learning Takeaways
- Learned how to connect a Java application to H2 with JDBC, bind parameters safely with `PreparedStatement`, and map `ResultSet` rows to `Product` objects.
- Maintaining consistency between the database and in-memory collections after updates or deletions was the main practical challenge.
```[span_1](start_span)[span_1](end_span)

---

### 3. Assignments #9 & #10 — Spring Boot REST API & Spring JDBC (`Karypov Dolot proj10`)

```markdown
# Spring Boot REST API & Spring JDBC Integration (Assignments #9 & #10)

An academic Java web project for the Object-Oriented Programming course at Ala-Too International University (2nd-year Cybersecurity student). It evolves the `Product` / `Electronics` domain model into a three-tier REST service using Spring Boot, Spring JDBC, and an in-memory H2 database (`jdbc:h2:mem:productDB`).

## Architecture
- **Model (`karypov.dolotbek.demo.model`):** `Product`, `Electronics`, `ProductDetails`, `Supplier`, and `Taxable` / `Discountable` interfaces.
- **Service (`karypov.dolotbek.demo.service`):** `ProductService` (`@Service`) using constructor-injected `JdbcTemplate`, parameterized SQL queries, and `BeanPropertyRowMapper<>(Electronics.class)`.
- **Controller (`karypov.dolotbek.demo.controller`):** `ProductController` (`@RestController`, `@RequestMapping("/api/products")`) exposing `GET`, `POST`, `PUT`, and `DELETE` endpoints.
- **Resources:** `application.properties`, `schema.sql`, and `data.sql`.

## How to Run & Verify
1. Start `DemoApplication` and confirm embedded server startup, HikariCP initialization, and H2 setup.
2. Test `/api/products` and `/api/products/{id}` endpoints in the browser and Swagger UI.
3. Inspect table rows and newly created entries (`E-101`–`E-103`, `E-111`, `E-134`) in the H2 Console (`/h2-console`).

## Learning Takeaways
- Gained introductory experience structuring a layered Spring Boot application (`controller`, `service`, `model`) and querying data with `JdbcTemplate`.
- Configuring startup SQL scripts and matching request/database fields accurately took careful verification during testing.
```[span_2](start_span)[span_2](end_span)[span_3](start_span)[span_3](end_span)[span_4](start_span)[span_4](end_span)[span_5](start_span)[span_5](end_span)[span_6](start_span)[span_6](end_span)[span_7](start_span)[span_7](end_span)

Вставляй каждый блок в соответствующий `README.md` на GitHub и делай коммит.
