package RECURSION;
import java.util.Scanner;
public class reverseusingrecursion {
    public static int  reverse(int n, int r){
        if(n==0) return r;
      return   reverse(n/10,r*10+(n%10));
    }

    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        int c=reverse(n,0);
        System.out.println(c+" ");
    }
}
