package IF_ELSE;
import java.util.Scanner;
public class prectics {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        if(n<69){
            System.out.println("it is smaller than 69: ");
        }
        else{
            System.out.println("it is not smaller than 69: ");
        }
    }
}
