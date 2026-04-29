package PATTERNPRINTING;
import java.util.Scanner;
public class startriangle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the row: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the column : ");
        m=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* "); // jo mera row number hai utna hi ander ka loop chalna chahiye
            }
            System.out.print("\n");
        }
    }
}
