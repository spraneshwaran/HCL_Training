import java.util.Scanner;

public class Online_Course_Fee_Calculation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int courseType=sc.nextInt();
        double courseFee=sc.nextDouble();
        Course c;
        if(courseType ==1 ){
            c=new ProgrammingCourse(courseFee);
        }
        else if(courseType == 2){
            c=new DataScienceCourse(courseFee);
        }
        else{
            c=new CloudCourse(courseFee);
        }
        double discount=c.calculateDiscount();
        System.out.println("Course Type: "+c.getCourseType());
        System.out.printf("Discount: %.2f%n",discount);
        System.out.printf("Final Fee: %.2f%n",c.calculateFinalFee(discount));
        sc.close();
    }
}
abstract class Course {
    double courseFee;
    Course(double courseFee){
        this.courseFee=courseFee;
    }
    abstract double calculateDiscount();
    abstract String getCourseType();
    double calculateFinalFee(double discount){
        return courseFee - discount;
    }
}
class ProgrammingCourse extends Course{
    ProgrammingCourse(double courseFee){
        super(courseFee);
    }
    double calculateDiscount(){
        return courseFee * 0.1;
    }
    String getCourseType(){
        return "Programming";
    }
}
class DataScienceCourse extends Course{
    DataScienceCourse(double courseFee){
        super(courseFee);
    }
    double calculateDiscount(){
        return courseFee * 0.15;
    }
    String getCourseType(){
        return "Data Science";
    }
}
class CloudCourse extends Course{
    CloudCourse(double courseFee){
        super(courseFee);
    }
    double calculateDiscount(){
        return courseFee * 0.05;
    }
    String getCourseType(){
        return "Cloud";
    }
}