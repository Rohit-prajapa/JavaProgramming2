package BASICOFJAVA2;
import java.util.Scanner;
public class simpleinterest {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double p;
        System.out.print("enter the principal value: ");
        p=sc.nextDouble();

        double r;
        System.out.print("enter the rate: ");
        r=sc.nextDouble();

        double t;
        System.out.print("enter the time: ");
        t=sc.nextDouble();

        double si=(p*r*t)/100;

        System.out.println("the simple interst is : "+si);


    }
}
