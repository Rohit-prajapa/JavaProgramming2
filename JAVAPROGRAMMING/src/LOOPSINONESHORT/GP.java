package LOOPSINONESHORT;
import java.util.Scanner;
public class GP {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        int a=1;
        for(int i=1; i<=n; i++){
            System.out.print(a+" ");
            a=a*2;
        }
    }
}
