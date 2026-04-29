package IF_ELSE;
import java.util.Scanner;
public class isinterger {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double n;
        System.out.print("enter the number: ");
        n=sc.nextDouble();

        int a=(int)n;
        if(n-a>0){
            System.out.println("not interger: ");
        }
        else{
            System.out.println("it is  integer: ");
        }
    }

}
