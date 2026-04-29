package PATTERNPRINTING2;
import java.util.Scanner;
public class smallcapitalalphabet {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i%2!=0)  System.out.print((char)(i+96)+ " ");
                 else  System.out.print((char)(i+64)+ " ");
            }
            System.out.println();
        }
    }
}
