package PATTERNPRINTING2;
import java.util.Scanner;
public class numericalspiral {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                System.out.print(Math.min(i,j)+" ");
            }
            System.out.println();
        }
    }
}
