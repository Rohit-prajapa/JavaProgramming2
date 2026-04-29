package RECURSION;
import java.util.Scanner;
public class AraisedtoPowreB {
    public static int power(int a, int b){
        if(b==0) return 1;
        return a*power(a,b-1);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the base value: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the power value: ");
        b=sc.nextInt();

        int c=power(a,b);
        System.out.println(a+" raised to power "+b+" is "+c);
    }
}
