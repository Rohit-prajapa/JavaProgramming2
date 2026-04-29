package PATTERNPRINTING2;
import java.util.Scanner;
public class alphabettriangleulta {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n+1-i; j++){
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();
        }
    }
}
