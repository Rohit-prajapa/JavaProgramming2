package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class evenodd {
    static void main() {
       Scanner sc=new Scanner(System.in);
       int n;
        System.out.print("enter the number");
        n=sc.nextInt();
        if(n%2==0) {
            System.out.println("even number");
        }
        else {
            System.out.println("odd number");
        }
    }
}
