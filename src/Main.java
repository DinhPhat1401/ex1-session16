import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static HashMap<Integer, Product> productList = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;
    public static void main(String[] args) {

        while (true) {
            System.out.println("------Product Management System------");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Product");
            System.out.println("5. Filter Product (by price > 100)");
            System.out.println("6. Total value of products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = 0;
            try{
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input, please enter a number from 0 to 6.");
                continue;
            }
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    editProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    displayProduct();
                    break;
                case 5:
                    filterProduct();
                    break;
                case 6:
                    totalValue();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice, please enter a number from 0 to 6.");
            }

        }
    }
    public static void addProduct () {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter product price: ");
        double price = Double.parseDouble(scanner.nextLine());
        Product product = new Product(nextId++ , name, price);
        productList.put(product.getId(), product);
        System.out.println("Product added successfully!");
    }
    public static void editProduct () {
        System.out.print("Enter product ID to edit: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Product product = productList.get(id);
            if (product != null) {
                System.out.print("Enter new product name: ");
                String newName = scanner.nextLine();
                product.setName(newName);
                System.out.print("Enter new product price: ");
                double newPrice = Double.parseDouble(scanner.nextLine());
                product.setPrice(newPrice);
            } else {
                System.out.println("Product not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input, please enter a number.");
        }
    }

    public static void deleteProduct () {
        System.out.print("Enter product ID to delete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            if (productList.containsKey(id)) {
                productList.remove(id);
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input, please enter a number.");
        }
    }
    public static void displayProduct () {
        System.out.println("Products:");
        for (Product product : productList.values()) {
            System.out.println(product);
        }
    }
    public static void filterProduct () {
        double priceThreshold = 100.0;
        System.out.println("Products with price greater than " + priceThreshold + ":");
        for (Product product : productList.values()) {
            if (product.getPrice() > priceThreshold) {
                System.out.println(product);
            }
        }
    }
    public static void totalValue () {
        double total = 0.0;
        for (Product product : productList.values()) {
            total += product.getPrice();
        }
        System.out.println("Total value of products: " + total);
    }
}