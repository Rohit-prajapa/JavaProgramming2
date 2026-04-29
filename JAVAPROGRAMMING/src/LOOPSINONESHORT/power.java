package LOOPSINONESHORT;
import java.util.Scanner;
public class power {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the base value :");
        a=sc.nextInt();

        int b;
        System.out.println("enter the power value : ");
        b=sc.nextInt();
        int result=1;

        for(int i=1; i<=b; i++){
            result=result*a;
        }
        System.out.println(a+" raised to power "+b+" is : "+result);
    }
}
