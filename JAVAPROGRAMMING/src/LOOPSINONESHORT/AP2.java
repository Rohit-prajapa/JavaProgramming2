package LOOPSINONESHORT;
import java.util.Scanner;
public class AP2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of term: ");
        n=sc.nextInt();
        int a=2;
        for(int i=1; i<=n; i++){
            System.out.print(a+" ");
            a=a+3;
        }
    }
}
