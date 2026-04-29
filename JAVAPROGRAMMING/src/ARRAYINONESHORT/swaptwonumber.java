package ARRAYINONESHORT;
import java.util.Scanner;
public class swaptwonumber {
    public static void swap(int a, int b){
        int temp=a;
        a=b;
        b=temp;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number : ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number : ");
        b=sc.nextInt();
        System.out.println(a+" "+b);

        swap(a,b);
        System.out.println(a+" "+b);
    }
}
