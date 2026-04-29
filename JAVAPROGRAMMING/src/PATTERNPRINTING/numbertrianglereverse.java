package PATTERNPRINTING;
import java.util.Scanner;
public class numbertrianglereverse {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number : ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if((i+j)>n) System.out.print(j+" ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
