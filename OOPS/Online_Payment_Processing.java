import java.util.Scanner;
public class Online_Payment_Processing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int paymentType=sc.nextInt();
        double paymentAmount=sc.nextDouble();
        Payment p;
        if(paymentType == 1){
            p=new CreditCardPayment();
        }
        else if(paymentType == 2){
            p=new UpiPayment();
        }
        else{
            p=new WalletPayment();
        }
        double transaction_Fee=p.calculateFee(paymentAmount);
        System.out.printf("Payment Amount: %.2f%n",paymentAmount);
        System.out.printf("Transaction Fee: %.2f%n",transaction_Fee);
        System.out.printf("Final Amount: %.2f%n",(paymentAmount+transaction_Fee));
        sc.close();
    }
}
interface Payment {
    public double calculateFee(double amount);
}
class CreditCardPayment implements Payment{
    public double calculateFee(double amount){
        return amount * 0.02;
    }
}
class UpiPayment implements Payment{
    public double calculateFee(double amount){
        return amount * 0.005;
    }
}
class WalletPayment implements Payment{
    public double calculateFee(double amount){
        return amount * 0.01;
    }
}