package WHILELOOPS;
import java.util.Scanner;
public class basicwhile {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();

        int i=1;
        while (i<=n){
                System.out.println(i);
            i++;
        }
    }
}
