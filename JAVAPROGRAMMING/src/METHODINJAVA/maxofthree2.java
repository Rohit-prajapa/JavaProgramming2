package METHODINJAVA;
import java.util.Scanner;
public class maxofthree2 {
    public static void max(int a, int b, int c){
        if(a>=b && a>=c) System.out.print(a+"is greater: ");
        else if(b>=a && b>=c) System.out.print(b+" is greater: ");
        else System.out.print(c+" is greater: ");
    }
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

        max(a,b,c);

    }
}
