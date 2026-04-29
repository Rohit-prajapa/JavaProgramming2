package FUNCTION;
import java.util.Scanner;
public class returntype {
    public static void sum(int a, int b){
        System.out.println("the sum of the given number is :"+(a+b));
    }
    static void main() {
        Scanner sc=new Scanner(System.in);

        int a;
        System.out.println("enter the 1st number :");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number : ");
        b=sc.nextInt();
        sum(a,b);

    }
}
