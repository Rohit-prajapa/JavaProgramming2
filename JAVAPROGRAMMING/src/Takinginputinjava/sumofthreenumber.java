package Takinginputinjava;
import java.util.Scanner;
public class sumofthreenumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the 1st number : ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number : ");
        b=sc.nextInt();

        int c;
        System.out.print("enter the 3rd number : ");
        c=sc.nextInt();

        int sum=a+b+c;
        System.out.println("the sum of the three number is " +sum);
    }
}
