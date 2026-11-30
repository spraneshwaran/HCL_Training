import java.util.Scanner;

public class Vehicle_Rental_System {
    public static void main(String[]args)   {
        Scanner sc=new Scanner(System.in);
        int vehicleType=sc.nextInt();
        int rentalDays=sc.nextInt();
        Vehicle v;
        if(vehicleType == 1){
            v=new Car();
        }
        else if(vehicleType == 2){
            v=new Bike();
        }
        else{
            v=new Truck();
        }
        System.out.println("Vehicle Type: "+v.getVehicleType());
        System.out.printf("Rental Charge: %.2f%n",v.calculateRentalCharge(rentalDays));
        sc.close();
    }
}
abstract class Vehicle{
    double dailyRate;
    Vehicle(double dailyRate){
        this.dailyRate=dailyRate;
    }
    abstract String getVehicleType();
    double calculateRentalCharge(int rentalDays){
        return rentalDays * dailyRate;
    }
}
class Car extends Vehicle{
    Car(){
        super(1500.0);
    }
    String getVehicleType(){
        return "Car";
    }
}
class Bike extends Vehicle{
    Bike(){
        super(600.0);
    }
    String getVehicleType(){
        return "Bike";
    }
}
class Truck extends Vehicle{
    Truck(){
        super(3000.0);
    }
    String getVehicleType(){
        return "Truck";
    }
}