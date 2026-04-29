package LOOPSINONESHORT;
import java.util.Scanner;
public class prectics6 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of trem: ");
        n=sc.nextInt();
        int a=4;
        for(int i=1; i<=n; i++){
            System.out.print(a+" ");
            a=a+6;
        }
    }
}
