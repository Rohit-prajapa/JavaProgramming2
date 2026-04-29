package PATTERNPRINTING;
import java.util.Scanner;
public class starcross {
    static void main() {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.print("enter the number : ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the column name: ");
        m=sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                if((i==j) || (i+j)==n+1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

}
