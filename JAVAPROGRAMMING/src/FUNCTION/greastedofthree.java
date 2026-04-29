package FUNCTION;
import java.util.Scanner;
public class greastedofthree {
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
        int max=Math.max(a,Math.max(b,c));

        System.out.print("greatest of three is : "+max);
    }
}
