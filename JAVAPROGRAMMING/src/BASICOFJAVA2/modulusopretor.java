package BASICOFJAVA2;
import java.util.Scanner;
public class modulusopretor {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the 1st number:" );
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number: ");
        b=sc.nextInt();

        int c=a%b;
        System.out.println(a+" modulus "+b+" is "+c);
    }
}
