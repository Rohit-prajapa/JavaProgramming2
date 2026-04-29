package IF_ELSE;
import java.util.Scanner;
public class prectics9 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();

        int p=(n>=0)? 100: 0;
        System.out.println(p);
    }
}
