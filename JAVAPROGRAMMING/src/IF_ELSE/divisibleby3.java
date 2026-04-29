package IF_ELSE;
import java.util.Scanner;
public class divisibleby3 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        if(n%3==0){
            System.out.println("it is divisible by 3: ");
        }
        else{
            System.out.println("it is not divisible by 3:");
        }
    }
}
