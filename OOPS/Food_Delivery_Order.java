import java.util.Scanner;

public class Food_Delivery_Order {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int deliveryType=sc.nextInt();
        double orderAmount=sc.nextDouble();
        Delivery d;
        if(deliveryType == 1){
            d=new RegularDelivery(orderAmount);
        }
        else{
            d=new ExpressDelivery(orderAmount);
        }
        System.out.printf("%.2f",d.calculateDeliveryCharge());
        sc.close();
    }
}
abstract class Delivery {
    double orderAmount;
    Delivery(double orderAmount){
        this.orderAmount=orderAmount;
    }
    abstract double calculateDeliveryCharge();
}
class RegularDelivery extends Delivery{
    RegularDelivery(double orderAmount){
        super(orderAmount);
    }
    double calculateDeliveryCharge(){
        return orderAmount + 40.0;
    }
}
class ExpressDelivery extends Delivery{  
    ExpressDelivery(double orderAmount)  {
        super(orderAmount);
    }
    double calculateDeliveryCharge(){
        return orderAmount + 80.0 + (orderAmount * 0.05);
    }
}