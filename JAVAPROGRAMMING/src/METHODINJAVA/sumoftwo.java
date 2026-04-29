package METHODINJAVA;
import java.util.Scanner;
public class sumoftwo {
    public static void sum(int a, int b){
        int c=a+b;
        System.out.println("the sum of the given number is :"+c);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the 1st number: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number: ");
        b=sc.nextInt();

        sum(a,b);
    }
}
