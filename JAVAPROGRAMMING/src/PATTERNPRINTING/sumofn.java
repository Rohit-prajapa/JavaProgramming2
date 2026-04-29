package PATTERNPRINTING;
import java.util.Scanner;
public class sumofn {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        int sum=0;
        for(int i=1; i<=n; i++){
            sum=sum+i;
        }
        System.out.println("the sum of the given number is :" +sum);
    }
}
