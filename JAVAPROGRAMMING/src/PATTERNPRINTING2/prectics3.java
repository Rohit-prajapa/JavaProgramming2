package PATTERNPRINTING2;
import java.util.Scanner;
public class prectics3 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if(i%2==0) System.out.print((char)(j+64)+" ");
               else  System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
