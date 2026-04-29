package BASICOFJAVA2;
import java.util.Scanner;
public class volumeofsphere {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double radius;
        System.out.println("enter the radius of the volume: ");
        radius=sc.nextDouble();

        double volume=(4/3)*3.14*radius*radius*radius;
        System.out.println("the volume of the sphere is :"+volume);
    }
}
