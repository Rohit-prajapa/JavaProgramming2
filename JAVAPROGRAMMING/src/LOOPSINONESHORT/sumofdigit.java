package LOOPSINONESHORT;
import java.util.Scanner;
public class sumofdigit {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int sum=0;
        while(n>0){
            int ld=n%10;
            sum=sum+ld;
            n=n/10;

        }
        System.out.print("the sum of the given number is: "+sum);
    }
}
