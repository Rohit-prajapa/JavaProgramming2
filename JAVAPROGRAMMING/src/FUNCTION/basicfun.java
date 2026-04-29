package FUNCTION;
import java.util.Scanner;
public class basicfun {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the base values: ");
        a=sc.nextInt();
        int b;
        System.out.print("enter the power value: ");
        b=sc.nextInt();
        int pow=1;
        for(int i=1; i<=b; i++){
             pow=pow*a;
        }
        System.out.print(pow);
    }
}
