import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Product {
    private int id;
    private String name;
    private int quantity;
    private double price;

    public Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    public void setName(String name) { this.name = name; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
}

class Inventory<T extends Product> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public T findById(int id) {
        for (T item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public boolean deleteById(int id) {
        return items.removeIf(item -> item.getId() == id);
    }

    public List<T> searchByName(String keyword) {
        List<T> results = new ArrayList<>();
        String lower = keyword.toLowerCase();
        for (T item : items) {
            if (item.getName().toLowerCase().contains(lower)) {
                results.add(item);
            }
        }
        return results;
    }

    public List<T> getAllSorted(Comparator<T> comparator) {
        List<T> copy = new ArrayList<>(items);
        if (comparator != null) {
            copy.sort(comparator);
        }
        return copy;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

public class InventoryManager {
    static Inventory<Product> inventory = new Inventory<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Smart Inventory Manager ---");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View All Products");
            System.out.println("5. Sort by Price");
            System.out.println("6. Sort by Quantity");
            System.out.println("7. Search by Name");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addProduct(sc);
                    break;
                case 2:
                    updateProduct(sc);
                    break;
                case 3:
                    deleteProduct(sc);
                    break;
                case 4:
                    displayProducts(inventory.getAllSorted(null));
                    break;
                case 5:
                    displayProducts(inventory.getAllSorted(Comparator.comparingDouble(Product::getPrice)));
                    break;
                case 6:
                    displayProducts(inventory.getAllSorted(Comparator.comparingInt(Product::getQuantity)));
                    break;
                case 7:
                    searchProduct(sc);
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        sc.close();
    }

    static void addProduct(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (inventory.findById(id) != null) {
            System.out.println("Product with ID " + id + " already exists.");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        inventory.addItem(new Product(id, name, qty, price));
        System.out.println("Product added.");
    }

    static void updateProduct(Scanner sc) {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        Product p = inventory.findById(id);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }
        System.out.print("Enter new Name: ");
        p.setName(sc.nextLine().trim());
        System.out.print("Enter new Quantity: ");
        p.setQuantity(sc.nextInt());
        System.out.print("Enter new Price: ");
        p.setPrice(sc.nextDouble());
        sc.nextLine();
        System.out.println("Product updated.");
    }

    static void deleteProduct(Scanner sc) {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (inventory.deleteById(id)) {
            System.out.println("Product deleted.");
        } else {
            System.out.println("Product not found.");
        }
    }

    static void searchProduct(Scanner sc) {
        System.out.print("Enter name to search: ");
        String name = sc.nextLine().trim();
        displayProducts(inventory.searchByName(name));
    }

    static void displayProducts(List<Product> list) {
        if (list.isEmpty()) {
            System.out.println("No products to display.");
            return;
        }
        System.out.println("\nID\tName\t\tQuantity\tPrice");
        for (Product p : list) {
            System.out.printf("%d\t%-12s\t%d\t\t%.2f%n",
                    p.getId(), p.getName(), p.getQuantity(), p.getPrice());
        }
    }
}
