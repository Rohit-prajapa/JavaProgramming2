package FUNCTION.combi2;
import java.util.Scanner;
public class prectics {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the value of n: ");
        n=sc.nextInt();
        int r;
        System.out.print("enter the value of r: ");
        r=sc.nextInt();
        int a=1;
        for(int i=1; i<=n; i++){
            a=a*i;
        }
        int b=1;
        for(int i=1; i<=r; i++){
            b=b*i;
        }
        int c=1;
        for(int i=1; i<=n-r; i++){
            c=c*i;
        }
        int result=a/(b*c);
        System.out.println(result);

    }
}
