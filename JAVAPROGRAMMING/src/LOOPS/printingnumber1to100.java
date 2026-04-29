package LOOPS;
import java.util.Scanner;
public class printingnumber1to100 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            System.out.print(i+ " ");
        }
    }
}
