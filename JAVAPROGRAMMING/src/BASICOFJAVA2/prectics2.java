package BASICOFJAVA2;
import java.util.Scanner;
public class prectics2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int l;
        System.out.print("enter the length of cube: ");
        l=sc.nextInt();

        int b;
        System.out.print("enter the breadth of the cube: ");
        b=sc.nextInt();

        int h;
        System.out.println("enter the heigh of the cube : ");
        h=sc.nextInt();

        int TSA=2*(l*b+b*h+h*l);
        System.out.println("the total surface area of the cube is "+TSA);
    }
}
