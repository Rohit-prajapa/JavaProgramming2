package Takinginputinjava;
import java.util.Scanner;
public class sumoftwonumber {
    static void main() {
        Scanner sc=new Scanner(System.in);

        int a;
        System.out.println("enter the 1st number");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number ");
        b=sc.nextInt();

        int sum=a+b;
        System.out.println("the sum of the given number is : " +sum);
    }
}
