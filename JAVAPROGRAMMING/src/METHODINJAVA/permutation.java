package METHODINJAVA;
import java.util.Scanner;
public class permutation {
    public static int fact(int n){
        int fact=1;
        for(int i=1; i<=n; i++){
            fact=fact*i;
        }
        return fact;
    }
    public static int npr(int n, int r){
        int a=fact(n);
        int b=fact(n-r);

        return a/b;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the value of n: ");
        n=sc.nextInt();

        int r;
        System.out.print("enter the value of r:");
        r=sc.nextInt();

        int c=npr(n,r);
        System.out.println(c+" ");
    }
}
