package METHODINJAVA;
import java.util.Scanner;
public class returntype {
    public static int sum(int a, int b){
        return a+b;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter 1st the number: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter 2nd the number: ");
        b=sc.nextInt();

        int c=sum(a,b);
        System.out.println(c+" ");

    }
}
