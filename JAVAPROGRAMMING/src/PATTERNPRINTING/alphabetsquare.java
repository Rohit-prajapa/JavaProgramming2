package PATTERNPRINTING;
import java.util.Scanner;
public class alphabetsquare{
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the row: ");
        n=sc.nextInt();

        int m;
        System.out.print("enter the column: ");
        m=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                System.out.print((char)(j+64) +" ");
            }
            System.out.print("\n");
        }
    }

}

