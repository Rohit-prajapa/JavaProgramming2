package LOOPS;
import java.util.Scanner;
public class highestfactor {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int hf=1;
        for(int i=1; i<=n/2; i++){
            if(n%i==0) hf=i;
        }
        System.out.println("the highest factor is : " +hf);
    }
}
