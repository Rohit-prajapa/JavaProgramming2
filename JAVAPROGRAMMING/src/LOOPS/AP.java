package LOOPS;
import java.util.Scanner;
public class AP {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        for(int i=1; i<=2*n-1; i=i+2){
            System.out.print(i+ " ");
        }
    }
}
