package IF_ELSE;
import java.util.Scanner;
public class fourdigitnoornot {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        if(n>=1000 && n<10000){
            System.out.println("it is a 4 digit number: ");
        }
        else{
            System.out.println("it is not a 4 digit number: ");
        }
    }
}
