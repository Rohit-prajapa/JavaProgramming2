package PATTERNPRINTING2;
import java.util.Scanner;
public class startriangleultame2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        int a=n;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=a; j++){
                System.out.print(j+" ");
            }
            a--;
            System.out.println();
        }
    }
}
