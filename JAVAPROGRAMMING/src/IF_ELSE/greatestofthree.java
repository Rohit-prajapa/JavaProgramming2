package IF_ELSE;
import java.util.Scanner;
public class greatestofthree {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter 1st the number: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number: ");
        b=sc.nextInt();

        int c;
        System.out.print("enter the 3rd number: ");
        c=sc.nextInt();

        if(a>=b && a>=c){
            System.out.println(a+" is greatest number: ");
        }
        else if(b>=a && b>=c){
            System.out.println(b+" is greatest number: ");
        }
        else{
            System.out.println(c+" is greatest number: ");
        }
    }
}
