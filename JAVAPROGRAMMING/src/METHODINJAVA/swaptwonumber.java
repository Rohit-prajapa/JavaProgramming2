package METHODINJAVA;
import java.util.Scanner;
public class swaptwonumber {
    public static void swap(int a, int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println(a+" "+b);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("Enter the 1st number: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number: ");
        b=sc.nextInt();

        System.out.println(a+" "+b);
        swap(a,b);

    }
}
