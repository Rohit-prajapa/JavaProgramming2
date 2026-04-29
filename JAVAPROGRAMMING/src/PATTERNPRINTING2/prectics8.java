package PATTERNPRINTING2;
import java.util.Scanner;
public class prectics8 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        int nsp=n-1;
        int nst=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=nsp; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=nst; j++){
                System.out.print("* ");
            }
            nsp--;
            nst+=2;
            System.out.println();
        }
    }
}
