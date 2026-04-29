package PATTERNPRINTING;
import java.util.Scanner;
public class reversenumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        int rev=0;
        int sum=0;
        while(n>0){
            int ld=n%10;
            rev=rev*10+ld;
            sum=sum+ld;
            n=n/10;
        }
        System.out.println("the reverse of the given number is :" +rev);
        System.out.println("the sum of the given number is : " +sum);
    }
}
