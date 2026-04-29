package RECURSION;
import java.util.Scanner;
public class print1ton3 {
    public static void print(int n){
        if(n==0) return;
        print(n-1);
        System.out.print(n+" ");

    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        print(n);
    }
}
