package LOOPS;
import java.util.Scanner;
public class printinghelloworldntimes {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            System.out.println("hello world");
        }
        System.out.println("\n");
    }
}
