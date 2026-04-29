package LOOPSINONESHORT;
import java.util.Scanner;
public class printnto1 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        for(int i=n; i>=1; i--){
            System.out.print(i+" ");
        }
    }
}
