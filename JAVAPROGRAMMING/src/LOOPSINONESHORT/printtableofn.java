package LOOPSINONESHORT;
import java.util.Scanner;
public class printtableofn {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        for(int i=1; i<=10; i++){
            System.out.print((n*i)+" ");
        }
    }
}
