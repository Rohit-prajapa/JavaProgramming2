package Takinginputinjava;
import java.util.Scanner;
public class areaofcircle {
    static void main() {
        Scanner sc=new Scanner(System.in);
       int radius;
        System.out.print("enter the radius of the circle");
        radius=sc.nextInt();
        double area=3.14*radius*radius;
        System.out.print("the area of the circle is " +area);


    }
}
