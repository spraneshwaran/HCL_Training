import java.util.Scanner;

public class Employee_Access_and_Permission_System {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("    EMPLOYEE ACCESS CONTROL SYSTEM");
        System.out.println("====================================");

        System.out.println("Select Employee Role:");
        System.out.println("1. Developer");
        System.out.println("2. Manager");
        System.out.println("3. Administrator");
        System.out.print("Enter your choice: ");

        int roleType = sc.nextInt();

        if (roleType < 1 || roleType > 3) {
            System.out.println("Invalid Employee Role!");
            sc.close();
            return;
        }

        System.out.print("Enter Required Access Level (1-3): ");
        int requiredLevel = sc.nextInt();

        if (requiredLevel < 1 || requiredLevel > 3) {
            System.out.println("Invalid Access Level!");
            sc.close();
            return;
        }

        AccessControl ac;

        if (roleType == 1) {
            ac = new Developer();
        }
        else if (roleType == 2) {
            ac = new Manager();
        }
        else {
            ac = new Administrator();
        }

        boolean hasAccess = ac.canAccess(requiredLevel);

        System.out.println("\n====================================");
        System.out.println("       ACCESS PERMISSION REPORT");
        System.out.println("====================================");

        System.out.println("Employee Role: " + ac.getRole());
        System.out.println("Access Level: " + ac.getAccessLevel());
        System.out.println("Required Level: " + requiredLevel);

        System.out.println("------------------------------------");

        System.out.println("Access Status: " + (hasAccess ? "ACCESS GRANTED" : "ACCESS DENIED"));

        System.out.println("====================================");
        System.out.println("Thank you for using the access control system!");

        sc.close();
    }
}

interface AccessControl {

    String getRole();

    int getAccessLevel();

    boolean canAccess(int requiredLevel);
}

class Developer implements AccessControl {

    int accessLevel = 1;

    @Override
    public String getRole() {
        return "Developer";
    }

    @Override
    public int getAccessLevel() {
        return accessLevel;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return requiredLevel <= accessLevel;
    }
}

class Manager implements AccessControl {

    int accessLevel = 2;

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public int getAccessLevel() {
        return accessLevel;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return requiredLevel <= accessLevel;
    }
}

class Administrator implements AccessControl {

    int accessLevel = 3;

    @Override
    public String getRole() {
        return "Administrator";
    }

    @Override
    public int getAccessLevel() {
        return accessLevel;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return requiredLevel <= accessLevel;
    }
}
