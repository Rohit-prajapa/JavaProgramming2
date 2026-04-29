package IF_ELSE;
import java.util.Scanner;
public class intergerornot {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double n;
        System.out.println("enter the number: ");
        n=sc.nextDouble();
        int a=(int)n;
       if((n-a)>0){
           System.out.println("not a integer: ");
       }
       else{
           System.out.println("it is a interger: ");
       }

    }
}
