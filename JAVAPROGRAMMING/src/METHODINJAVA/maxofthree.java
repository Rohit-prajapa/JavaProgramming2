package METHODINJAVA;
import java.util.Scanner;
public class maxofthree {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the 1st number: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number: ");
        b=sc.nextInt();

        int c;
        System.out.print("enter the 3rd number: ");
        c=sc.nextInt();

        int d;
        System.out.println("enter the 4th number");
        d=sc.nextInt();

        System.out.println(Math.max(a,Math.max(b,Math.max(c,d))));
    }
}
