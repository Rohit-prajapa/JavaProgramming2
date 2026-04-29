package PATTERNPRINTING;
import java.util.Scanner;
public class numbersquare {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the row: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the column : ");
        m=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                System.out.print(i+" ");
            }
            System.out.print("\n");
        }
    }
}

