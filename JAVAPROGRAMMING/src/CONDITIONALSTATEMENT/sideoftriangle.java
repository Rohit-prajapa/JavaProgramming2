package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class sideoftriangle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st side : ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd side of triangle: ");
        b=sc.nextInt();

        int c;
        System.out.println("enter the 3rd side of the triagle : ");
        c=sc.nextInt();

        if((a+b)>c && (b+c)>a && (c+a)>b){
            System.out.println("it is a side of triangle : ");
        }
        else{
            System.out.println("it is not a side of triangle : ");
        }
    }
}
