package FUNCTION.combi2;
import java.util.Scanner;
public class pascaltriangle {
    public static int fact(int n){
        int fact=1;
        for(int i=1; i<=n; i++){
            fact=fact*i;
        }
        return fact;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the value of n: ");
        n=sc.nextInt();
        for(int i=0; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=0; j<=i; j++){
                int icj=fact(i)/(fact(j)*fact(i-j));
                System.out.print(icj+"   ");
            }
            System.out.println();
        }

    }
}
