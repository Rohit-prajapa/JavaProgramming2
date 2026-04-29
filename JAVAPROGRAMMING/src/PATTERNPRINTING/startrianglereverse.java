package PATTERNPRINTING;
import java.util.Scanner;
public class startrianglereverse {
    static void main() {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.print("enter the row : ");
        n=sc.nextInt();

//        int m;
//        System.out.print("enter the column: ");
//        m=sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if((i+j)<=n)  System.out.print("  ");
                  else  System.out.print("* ");
            }
            System.out.println();

        }
    }
}
