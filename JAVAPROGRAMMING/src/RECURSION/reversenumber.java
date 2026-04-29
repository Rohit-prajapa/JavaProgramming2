package RECURSION;
import java.util.Scanner;
public class reversenumber {
    public static int reverse(int n){
        int rev=0;
        while(n>0){
            int ld=n%10;
            rev=rev*10+ld;
            n=n/10;
        }
        return rev;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        int c=reverse(n);
        System.out.println(c+" ");
    }
}
