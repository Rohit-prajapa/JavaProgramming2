package BASICOFJAVA2;
import java.util.Scanner;
public class sumoftwo {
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
        System.out.println("the sum of the given number is "+sum);
    }
}
