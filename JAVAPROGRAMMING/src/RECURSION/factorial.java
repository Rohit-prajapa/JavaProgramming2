package RECURSION;
import java.util.Scanner;
public class factorial {
    public static int fact(int n){
        if(n==0 || n==1) return 1;
        return n*fact(n-1);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int c=fact(n);
        System.out.println(c+" ");
    }
}
