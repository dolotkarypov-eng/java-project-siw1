import java.io.*;
import java.util.*;

public class ProductService {
    private List<Product> productList = new ArrayList<>();
    private Set<Product> uniqueProducts = new HashSet<>();
    private Map<String, Product> productMap = new HashMap<>();
    private Map<String, List<Product>> categoryMap = new HashMap<>();
    private Queue<Product> orderQueue = new ArrayDeque<>();

    private static final String FILE_PATH = "products.txt";

    public ProductService() {
        loadFromFile();
    }

    public boolean addProduct(Product p) {
        if (productMap.containsKey(p.getId())) {
            System.out.println(" [!] Error: Product with ID '" + p.getId() + "' already exists!");
            return false;
        }
        productList.add(p);
        uniqueProducts.add(p);
        productMap.put(p.getId(), p);
        categoryMap.computeIfAbsent(p.getCategory(), k -> new ArrayList<>()).add(p);

        saveToFile();
        System.out.println(" [+] Product added successfully: " + p.getName() + " (ID: " + p.getId() + ")");
        return true;
    }

    public boolean deleteProduct(String id) {
        Product p = productMap.get(id);
        if (p != null) {
            productMap.remove(id);
            productList.remove(p);
            uniqueProducts.remove(p);
            if (categoryMap.containsKey(p.getCategory())) {
                categoryMap.get(p.getCategory()).remove(p);
            }
            saveToFile();
            System.out.println(" [-] Product ID '" + id + "' deleted synchronously from all collections and file.");
            return true;
        } else {
            System.out.println(" [!] Product ID '" + id + "' not found!");
            return false;
        }
    }

    public boolean adjustStock(String id, int amount) {
        Product p = productMap.get(id);
        if (p != null) {
            p.adjustInventory(amount);
            saveToFile();
            System.out.println(" [*] Stock updated for '" + p.getName() + "'. New quantity in warehouse: " + p.getQuantity());
            return true;
        } else {
            System.out.println(" [!] Product ID not found!");
            return false;
        }
    }

    public void displayUserStorefront() {
        System.out.println("\n=======================================================");
        System.out.println("                ONLINE STORE CATALOG                   ");
        System.out.println("=======================================================");
        for (Product p : productList) {
            System.out.printf(" ID: %-6s | Item: %-18s | Category: %-15s | Price: $%-8.2f | Status: %s\n",
                    p.getId(), p.getName(), p.getCategory(), p.getFinalPrice(),
                    (p.isInStock() ? "In Stock (" + p.getQuantity() + " available)" : "OUT OF STOCK"));
        }
        System.out.println("-------------------------------------------------------");
    }

    public void displayAdminWarehouseDetails() {
        System.out.println("\n=======================================================");
        System.out.println("            FULL ADMIN WAREHOUSE AUDIT                 ");
        System.out.println("=======================================================");
        for (Product p : productList) {
            p.displayInfo();
        }
        System.out.println("-------------------------------------------------------");
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Product p : productList) {
                writer.println(p.getId() + ";" + p.getName() + ";" + p.getCategory() + ";" +
                        p.getPrice() + ";" + p.getQuantity() + ";" + p.getSupplier().getCompanyName());
            }
        } catch (IOException e) {
            System.out.println(" [!] Error saving data: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(";");
                if (tokens.length >= 6) {
                    String id = tokens[0];
                    String name = tokens[1];
                    String category = tokens[2];
                    double price = Double.parseDouble(tokens[3]);
                    int qty = Integer.parseInt(tokens[4]);
                    String suppName = tokens[5];

                    String cleanName = suppName.toLowerCase().replaceAll("[^a-z0-9]", "");
                    Supplier supp = new Supplier(suppName, "contact@" + cleanName + ".com");

                    Product p;
                    if ("Food & Beverage".equalsIgnoreCase(category)) {
                        p = new FoodItem(id, name, price, qty, "2026-12-31", true, 1.0, "Kyrgyzstan", supp);
                    } else if ("Apparel".equalsIgnoreCase(category)) {
                        p = new Clothing(id, name, price, qty, "L", "Cotton", 0.5, "Imported", supp);
                    } else {
                        p = new Electronics(id, name, price, qty, 12, "Brand", 1.0, "Imported", supp);
                    }

                    productList.add(p);
                    uniqueProducts.add(p);
                    productMap.put(p.getId(), p);
                    categoryMap.computeIfAbsent(category, k -> new ArrayList<>()).add(p);
                }
            }
        } catch (IOException e) {
            System.out.println(" [!] Error loading data: " + e.getMessage());
        }
    }

    public Product findById(String id) { return productMap.get(id); }
    public List<Product> getByCategory(String category) { return categoryMap.getOrDefault(category, Collections.emptyList()); }

    public void enqueueOrder(Product p) {
        orderQueue.add(p);
        System.out.println(" [>] Order for " + p.getName() + " queued for processing!");
    }

    public void processNextOrder(InvoiceGenerator invoiceGen) {
        Product p = orderQueue.poll();
        if (p != null) {
            System.out.println("\n [Admin] Processing queued request via poll():");
            invoiceGen.generateInvoice(p);
        } else {
            System.out.println(" [i] Order queue is currently empty.");
        }
    }

    public List<Product> getProductsSorted(Comparator<Product> comparator) {
        List<Product> sortedList = new ArrayList<>(productList);
        if (comparator == null) Collections.sort(sortedList);
        else sortedList.sort(comparator);
        return sortedList;
    }

    public List<Product> getAllProducts() { return productList; }
    public int getQueueSize() { return orderQueue.size(); }
}