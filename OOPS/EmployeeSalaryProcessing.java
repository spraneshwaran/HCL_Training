import java.util.Scanner;

public class EmployeeSalaryProcessing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("       EMPLOYEE SALARY SYSTEM");
        System.out.println("====================================");

        System.out.println("Select Employee Type:");
        System.out.println("1. Full-Time Employee");
        System.out.println("2. Contract Employee");
        System.out.print("Enter your choice: ");

        int employeeType = sc.nextInt();

        if (employeeType != 1 && employeeType != 2) {
            System.out.println("Invalid Employee Type!");
            sc.close();
            return;
        }

        System.out.print("Enter Employee ID: ");
        int employeeId = sc.nextInt();

        System.out.print("Enter Employee Name: ");
        String employeeName = sc.next();

        Employee emp;

        double monthlySalary = 0;
        int workingDays = 0;
        double dailyRate = 0;

        if (employeeType == 1) {

            System.out.print("Enter Monthly Salary (Rs.): ");
            monthlySalary = sc.nextDouble();

            emp = new FullTimeEmployee(employeeId, employeeName, monthlySalary);

        }
        else {

            System.out.print("Enter Number of Working Days: ");
            workingDays = sc.nextInt();

            System.out.print("Enter Daily Rate (Rs.): ");
            dailyRate = sc.nextDouble();

            emp = new ContractEmployee(employeeId, employeeName, workingDays, dailyRate);
        }

        System.out.println("\n====================================");
        System.out.println("        EMPLOYEE SALARY SLIP");
        System.out.println("====================================");

        System.out.println("Employee Type: " + (employeeType == 1 ?"Full-Time Employee" : "Contract Employee"));

        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Name: " + emp.getEmployeeName());

        if (employeeType == 1) {
            System.out.printf("Monthly Salary: Rs. %.2f%n",monthlySalary);
        }
        else {
            System.out.println("Working Days: " + workingDays);
            System.out.printf("Daily Rate: Rs. %.2f%n", dailyRate);
        }

        System.out.println("------------------------------------");

        System.out.printf("Total Salary: Rs. %.2f%n",emp.calculateSalary());

        System.out.println("====================================");
        System.out.println("Thank you for using our salary system!");

        sc.close();
    }
}

abstract class Employee {

    private int employeeId;
    private String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    abstract double calculateSalary();

    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
}

class FullTimeEmployee extends Employee {

    double monthlySalary;

    FullTimeEmployee(int employeeId, String employeeName, double monthlySalary) {

        super(employeeId, employeeName);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class ContractEmployee extends Employee {

    int workingDays;
    double dailyRate;

    ContractEmployee(int employeeId, String employeeName,int workingDays, double dailyRate) {

        super(employeeId, employeeName);
        this.workingDays = workingDays;
        this.dailyRate = dailyRate;
    }

    @Override
    double calculateSalary() {
        return workingDays * dailyRate;
    }
}
