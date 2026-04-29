package IF_ELSE;
import java.util.Scanner;
public class divisibleby5ornot {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        if(n%5==0){
            System.out.println("it is divisible by 5");
        }
        else{
            System.out.println("it is not divisible by 5");
        }
    }
}
