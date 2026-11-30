import java.util.Scanner;

public class Employee_Performance_Bonus {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int employeeType=sc.nextInt();
        String employeeName=sc.next();
        Employee emp;
        double totalEarnings;
        if(employeeType == 1){
            double basicSalary=sc.nextDouble();
            int rating=sc.nextInt();
            emp=new TechnicalEmployee(employeeName, basicSalary, rating);
            totalEarnings=basicSalary+emp.calculateBonus();
        }
        else{
            double salesAmount=sc.nextDouble();
            emp=new SalesEmployee(employeeName, salesAmount);
            totalEarnings=salesAmount+emp.calculateBonus();
        }
        System.out.println("Employee Name: "+employeeName);
        System.out.printf("Bonus: %.2f\n",emp.calculateBonus());
        System.out.printf("Total Earnings: %.2f\n", totalEarnings);
        sc.close();
    }
}
abstract class Employee{
    String employeeName;
    Employee(String employeeName){
        this.employeeName=employeeName;
    }
    abstract double calculateBonus();
    abstract double  calculateBonus(double amount);
}
class TechnicalEmployee extends Employee{
    double basicSalary;
    int rating;

    TechnicalEmployee(String employeeName, double basicSalary, int rating){
        super(employeeName);
        this.basicSalary=basicSalary;
        this.rating=rating;
    }
    @Override 
    double calculateBonus(){
        return basicSalary * rating * 2 / 100;
    }
    double calculateBonus(double salary,int employeerating){
        return salary * employeerating * 2 /100;
    }
    @Override 
    double calculateBonus(double amount){
        return amount * rating * 2 / 100;
    }
}
class SalesEmployee extends Employee{
    double salesAmount;
    SalesEmployee(String employeeName, double salesAmount){
        super(employeeName);
        this.salesAmount=salesAmount;
    }
    @Override 
    double calculateBonus(){
        return salesAmount * 3 / 100;
    }
    @Override 
    double calculateBonus(double amount){
        return amount * 3 / 100;
    }
}
