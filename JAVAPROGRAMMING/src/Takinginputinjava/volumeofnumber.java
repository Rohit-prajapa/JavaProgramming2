package Takinginputinjava;
import java.util.Scanner;
public class volumeofnumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double radius;
        System.out.print("enter the radius of the sphere : ");
        radius=sc.nextDouble();
        double volume=4/3*3.14*radius*radius*radius;
        System.out.println("the volume of the sphere is " +volume);
    }
}
