package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class prectics9 {
    static void main() {
        Scanner sc=new Scanner(System.in);

        int a;
        System.out.print("enter the 1st number : ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number : ");
        b=sc.nextInt();

        int c;
        System.out.print("enter the 3rd  number : ");
        c=sc.nextInt();
        if(a>b){
            if(a>c){
                System.out.println(a+" is greater number: ");
            }
            else{
                System.out.println(c+" is greater number: ");
            }
        }
        else{
            if(b>c){
                System.out.println(b+" is largest : ");
            }
            else{
                System.out.println(c+" is largest ");
            }
        }

    }
}
