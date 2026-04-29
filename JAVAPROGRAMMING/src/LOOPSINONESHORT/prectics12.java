package LOOPSINONESHORT;
import java.util.Scanner;
public class prectics12 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int i=11;
        do{
            System.out.print(i+" ");
            i++;
        } while(i<=n);
    }
}
