package LOOPSINONESHORT;
import java.util.Scanner;
public class prectics7 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int a=99;
        for(int i=1; i<=n; i++){
            System.out.print(a+" ");
            a=a-4;
        }
    }
}
