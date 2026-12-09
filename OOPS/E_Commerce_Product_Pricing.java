import java.util.Scanner;

public class E_Commerce_Product_Pricing {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("       E-COMMERCE PRODUCT STORE");
        System.out.println("==================================");

        System.out.println("Select Product Category:");
        System.out.println("1. Electronics (12% Discount)");
        System.out.println("2. Clothing (20% Discount)");
        System.out.println("3. Grocery (5% Discount)");
        System.out.print("Enter your choice: ");

        int productType = sc.nextInt();

        if (productType < 1 || productType > 3) {
            System.out.println("\nInvalid Product Category!");
            sc.close();
            return;
        }

        System.out.print("Enter Product ID: ");
        int productId = sc.nextInt();

        System.out.print("Enter Product Name: ");
        String productName = sc.next();

        System.out.print("Enter Product Price (Rs.): ");
        double price = sc.nextDouble();

        Product p;

        if (productType == 1) {
            p = new ElectronicsProduct(productId, productName, price);
        }
        else if (productType == 2) {
            p = new ClothingProduct(productId, productName, price);
        }
        else {
            p = new GroceryProduct(productId, productName, price);
        }

        double discount = p.calculateDiscount();

        System.out.println("\n========== PRODUCT BILL ==========");
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.printf("Original Price: Rs. %.2f%n", price);
        System.out.printf("Discount: Rs. %.2f%n", discount);
        System.out.printf("Final Price: Rs. %.2f%n",p.calculateFinalPrice(discount));
        System.out.println("==================================");
        System.out.println("Thank you for shopping with us!");

        sc.close();
    }
}

abstract class Product {
    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    abstract double calculateDiscount();

    double calculateFinalPrice(double discount) {
        return price - discount;
    }
}

class ElectronicsProduct extends Product {

    ElectronicsProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.12;
    }
}

class ClothingProduct extends Product {

    ClothingProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.20;
    }
}

class GroceryProduct extends Product {

    GroceryProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.05;
    }
}
