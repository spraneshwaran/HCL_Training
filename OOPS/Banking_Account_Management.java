import java.util.*;
public class Banking_Account_Management {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("================================");
        System.out.println("     BANKING ACCOUNT SYSTEM");
        System.out.println("================================");
        
        System.out.println("Select Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        
        System.out.print("Enter your choice: ");
        int type = sc.nextInt();
        
        if (type != 1 && type != 2) {
            System.out.println("\nInvalid Account Type!");
            sc.close();
            return;
        }
        
        System.out.print("Enter Account Number: ");
        int accountNumber = sc.nextInt();
        
        System.out.print("Enter Initial Balance (Rs.): ");
        double balance = sc.nextDouble();
        BankAccount b;
        
        if (type == 1) {
            System.out.print("Enter Annual Interest Rate (%): ");
            double interestRate = sc.nextDouble();
            b = new SavingsAccount(accountNumber, balance, interestRate);
        }
        else {
            System.out.print("Enter Overdraft Limit (Rs.): ");
            double overdraftLimit = sc.nextDouble();
            b = new CurrentAccount(accountNumber, balance, overdraftLimit);
        }
        
        System.out.println("\n---------- ACCOUNT SUMMARY ----------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + (type == 1 ? "Savings Account" : "Current Account"));
        System.out.printf("Initial Balance: Rs. %.2f%n", balance);
        System.out.printf("Final Account Balance: Rs. %.2f%n",b.calculateFinalBalance());
        System.out.println("-------------------------------------");
        System.out.println("Thank you for using our banking services!");
        sc.close();
    }
}

abstract class BankAccount {
    int accountNumber;
    double balance;
    
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    abstract double calculateFinalBalance();
}

class SavingsAccount extends BankAccount {
    double interestRate;
    
    SavingsAccount(int accountNumber, double balance,double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }
    
    @Override
    double calculateFinalBalance() {
        return balance + (balance * interestRate / 100);
    }
}

class CurrentAccount extends BankAccount {
    double overdraftLimit;
    
    CurrentAccount(int accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    double calculateFinalBalance() {
        return balance + overdraftLimit;
    }
}
