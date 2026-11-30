import java.util.*;

public class Banking_Account_Management {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int type = sc.nextInt();
        int accountNumber = sc.nextInt();
        double balance = sc.nextDouble();
        BankAccount b;
        if (type == 1) {
            double interestRate = sc.nextDouble();
            b = new SavingsAccount(accountNumber, balance, interestRate);
        } else {
            double overdraftLimit = sc.nextDouble();
            b = new CurrentAccount(accountNumber, balance, overdraftLimit);
        }
        System.out.printf("%.2f%n", b.calculateFinalBalance());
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

    SavingsAccount(int accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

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

    double calculateFinalBalance() {
        return balance + overdraftLimit;
    }
}
