package IF_ELSE;
import java.util.Scanner;
public class prectics10 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        String result=(n>0)? "positive number":(n<0? "negative number": "zero");
        System.out.println(result);

    }
}
