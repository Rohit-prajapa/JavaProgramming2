package IF_ELSE;
import java.util.Scanner;
public class ternaryopretor {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        System.out.println((n%2==0)? "even": "odd");

    }
}
