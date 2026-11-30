import java.util.Scanner;

public class Employee_Access_and_Permission_System {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int roleType=sc.nextInt();
        int requiredLevel=sc.nextInt();
        AccessControl ac;
        if(roleType == 1){
            ac=new Developer();
        }
        else if(roleType == 2){
            ac=new Manager();
        }
        else{
            ac=new Administrator();
        }
        System.out.println("Role: "+ac.getRole());
        System.out.println("Access Level: "+ac.getAccessLevel());
        System.out.println("Can Access: "+ac.canAccess(requiredLevel));
        sc.close();
    }
}
interface AccessControl{
    String getRole();
    int getAccessLevel();
    boolean canAccess(int requiredLevel);
}
class Developer implements AccessControl{
    int accessLevel=1;
    public String getRole(){
        return "Developer";
    }
    public int getAccessLevel(){
        return accessLevel;
    }
    public boolean canAccess(int requiredLevel){
        return (requiredLevel<=accessLevel);
    }
}
class Manager implements AccessControl{
    int accessLevel=2;
    public String getRole(){
        return "Manager";
    }
    public int getAccessLevel(){
        return accessLevel;
    }
    public boolean canAccess(int requiredLevel){
        return (requiredLevel<=accessLevel && requiredLevel>=1);
    }
}
class Administrator implements AccessControl{
    int accessLevel=3;
    public String getRole(){
        return "Administrator";
    }
    public int getAccessLevel(){
        return accessLevel;
    }
    public boolean canAccess(int requiredLevel){
        return (requiredLevel<=accessLevel && requiredLevel>=1);
    }
}