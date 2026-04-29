package FUNCTION.combi2;
import java.util.Scanner;
public class swaptwwonumber {
    public static void swap(int a , int b){
//        int temp=a;
//        a=b;
//        b=temp;
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println(a+"  "+b);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the 1st number : ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number : ");
        b=sc.nextInt();
        System.out.println(a+"  "+b);
        swap(a,b);

    }
}
