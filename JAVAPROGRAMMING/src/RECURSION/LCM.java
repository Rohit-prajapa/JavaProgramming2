package RECURSION;
import java.util.Scanner;
public class LCM {
    public static int lcm(int a, int b){
        int max=(a>b)? a: b;
        for(int i=max; i<=a*b; i++){
            if(i%a==0 && i%b==0){
                return i;
            }
        }
        return a*b;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);

        int a;
        System.out.print("enter the 1st number: ");
        a=sc.nextInt();

        int b;
        System.out.print("enter the 2nd number: ");
        b=sc.nextInt();

        int c=lcm(a,b);
        System.out.println(c+" ");
    }
}
