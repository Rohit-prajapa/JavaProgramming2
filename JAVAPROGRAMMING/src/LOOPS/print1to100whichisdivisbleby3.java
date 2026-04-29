package LOOPS;
import java.util.Scanner;
public class print1to100whichisdivisbleby3 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number :");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            if(i%3==0){
                System.out.println(i);
            }
        }
    }
}
