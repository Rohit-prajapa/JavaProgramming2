package FUNCTION;
import java.util.Scanner;
public class combination {
    public static int fact(int n){
        int fact=1;
        for(int i=1; i<=n; i++){
            fact=fact*i;
        }
        return fact;
    }
    public static int ncr(int n, int r){
        int a=fact(n);
        int b=fact(r);
        int c=fact(n-r);

        int result=a/(b*c);
        return result;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the value of n: ");
        n=sc.nextInt();
        int r;
        System.out.print("enter the value of r:");
        r=sc.nextInt();
        int c=ncr(n,r);
        System.out.println(c);

    }
}

