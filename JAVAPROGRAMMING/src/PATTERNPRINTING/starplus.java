package PATTERNPRINTING;
import java.util.Scanner;
public class starplus {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the  row number : ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the column : ");
        m=sc.nextInt();
        int mid=n/2+1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
               if(i==mid || j==mid){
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
