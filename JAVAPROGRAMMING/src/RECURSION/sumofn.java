package RECURSION;
import java.util.Scanner;
public class sumofn {
    public static int sum(int n){
        if(n==1) return 1;
        return n+sum(n-1);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
       int c= sum(n);
        System.out.print(c+" ");
    }
}
