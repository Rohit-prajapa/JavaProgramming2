package PATTERNPRINTING;
import java.util.Scanner;
public class hollowrectangle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number");
        n=sc.nextInt();

        int m;
        System.out.print("enter the column: ");
        m=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
               if((i==1 || i==n ) || ( j==1 || j==m)){
                   System.out.print("* ");
               }
               else{
                   System.out.print("  ");
               }
            }
            System.out.print("\n");
        }
    }
}
