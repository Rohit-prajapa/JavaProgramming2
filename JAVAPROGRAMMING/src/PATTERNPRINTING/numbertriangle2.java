package PATTERNPRINTING;
import java.util.Scanner;
public class numbertriangle2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
