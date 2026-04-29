package PATTERNPRINTING;
import java.util.Scanner;
public class alphabettriaangleulta {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the row number : ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the column: ");
        m=sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print((char)(j+64)+" ");
            }
            System.out.print("\n");
        }
    }
}
