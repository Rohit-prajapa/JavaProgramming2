package IF_ELSE;
import java.util.Scanner;
public class prectics7 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        System.out.println((n%5==0)? "divisible by 5": "not divisible by 5");
    }
}
