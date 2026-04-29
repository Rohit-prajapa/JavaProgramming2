package RECURSION;
import java.util.Scanner;
public class printnto1 {
    public static void print(int n){
        if(n==0) return;
        System.out.print(n+" ");
        print(n-1);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        print(n);
    }
}
