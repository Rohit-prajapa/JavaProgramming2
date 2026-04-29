package PATTERNPRINTING;
import java.util.Scanner;
public class sumofdigit {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        int sum=0;
        while(n>0){
            int ld=n%10;
            n=n/10;
            sum=sum+ld;
        }
        System.out.println("the sum of the digit is :"+sum);
    }
}
