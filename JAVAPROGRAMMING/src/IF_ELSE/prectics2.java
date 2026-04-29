package IF_ELSE;
import java.util.Scanner;
public class prectics2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();

        if(n%5==0 && n%3==0){
            System.out.println("it is divisible by 5 and 3:");
        }

        else if(n%5==0){
            System.out.println("it is divisible by 5 ");
        }
        else if(n%3==0){
            System.out.println("it is divisible by 3:");
        }


        else{
            System.out.println("it is divisible by 5 or 3:");
        }
    }
}
