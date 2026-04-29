package PATTERNPRINTING;
import java.util.Scanner;
public class sumofevendigit {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        int sum=0;
        while(n>0){
            int ld=n%10;
            if(n%2==0){
                sum=sum+ld;
            }
            n=n/10;
        }
        System.out.println("the product of the given digit is : " +sum);
    }
}
