package LOOPSINONESHORT;
import java.util.Scanner;
public class prectics13 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int sum=0;
        int rev=0;
        while(n>0){
            int ld=n%10;
            sum=sum+ld;
            rev=rev*10+ld;
            n=n/10;
        }
        System.out.println("the sum of the given number is : "+sum);
        System.out.println("the reverse of the givem number is "+rev);
    }
}
