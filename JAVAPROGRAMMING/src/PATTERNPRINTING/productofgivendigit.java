package PATTERNPRINTING;
import java.util.Scanner;
public class productofgivendigit {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        int product=1;
        while(n>0){
            int ld=n%10;
           if(ld!=0) {
               product = product * ld;
           }
            n=n/10;
        }
        System.out.println("the product of the given digit is : " +product);
    }
}
