package RECURSION;
import java.util.Scanner;
public class powerfunctionusinglogrithms {
    public static int power(int a, int b){
        if(b==0) return 1;
        int ans=power(a,b/2);
        if(b%2==0) return ans*ans;
        else return a*ans*ans;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("enter the base: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the power: ");
        b=sc.nextInt();

        int c=power(a,b);
        System.out.println(a+" raised to power "+b+" is "+c);
    }
}
