package FUNCTION;
import java.util.Scanner;
public class sumreturn {
    public static int sum(int a, int b){
        return a+b;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number : ");
        a=sc.nextInt();
        int b;
        System.out.println("enter the 2nd number : ");
        b=sc.nextInt();
        int c=sum(a,b);
        System.out.println("the sum of the given number is : "+c);
    }
}
