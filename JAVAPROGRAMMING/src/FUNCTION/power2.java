package FUNCTION;
import java.util.Scanner;
public class power2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the base value: ");
        a=sc.nextInt();
        int b;
        System.out.print("enter the 2nd number : ");
        b=sc.nextInt();
        System.out.println(Math.pow(a,b));
    }
}
