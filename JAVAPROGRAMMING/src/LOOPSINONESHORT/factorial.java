package LOOPSINONESHORT;
import java.util.Scanner;
public class factorial {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        int fact=1;
        for(int i=1; i<=n; i++){
            fact=fact*i;
        }
        System.out.println("the factorial of the given number is "+fact);
    }
}
