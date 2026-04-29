package RECURSION;
import java.util.Scanner;
public class drecesingandincresing {
    public static void print(int n){
        if(n==0) return;
        System.out.print(n+" ");
        print(n-1);
        System.out.print(n+" ");
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        print(n);
    }
}
