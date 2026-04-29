package BASICOFJAVA2;
import java.util.Scanner;
public class areaofcircle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double radius;
        System.out.print("enter the radius of the circle: ");
        radius=sc.nextDouble();
        double area=3.14*radius*radius;
        System.out.println("the area of the circle is :"+area);
    }
}
