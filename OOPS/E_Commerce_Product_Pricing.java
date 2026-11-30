import java.util.Scanner;

public class E_Commerce_Product_Pricing {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int productType=sc.nextInt();
        int productId=sc.nextInt();
        String productName=sc.next();
        double price=sc.nextDouble();
        Product p;
        if(productType == 1){
            p=new ElectronicsProduct(productId,productName,price);
        }
        else if(productType == 2){
            p=new ClothingProduct(productId,productName,price);
        }
        else{
            p=new GroceryProduct(productId,productName,price);
        }
        double discount=p.calculateDiscount();
        System.out.println("Product ID: "+productId);
        System.out.println("Product Name: "+productName);
        System.out.printf("Discount: %.2f%n",discount);
        System.out.printf("Final Price: %.2f",p.calculateFinalPrice(discount));
        sc.close();
    }
}
abstract class Product{
    int productId;
    String productName;
    double price;
    Product(int productId, String productName, double price){
        this.productId=productId;
        this.productName=productName;
        this.price=price;
    }
    abstract double calculateDiscount();
    double calculateFinalPrice(double discount){
        return price-discount;
    }
}
class ElectronicsProduct extends Product{

    public ElectronicsProduct(int productId,String productName,double price) {
        super(productId,productName,price);
    }
    
    double calculateDiscount(){
        return price * 0.12;
    }
}
class ClothingProduct extends Product{

    public ClothingProduct(int productId,String productName,double price) {
        super(productId,productName,price);
    }
    
    double calculateDiscount(){
        return price * 0.2;
    }
}
class GroceryProduct extends Product{

    public GroceryProduct(int productId,String productName,double price) {
        super(productId,productName,price);
    }
    
    double calculateDiscount(){
        return price * 0.05;
    }
}