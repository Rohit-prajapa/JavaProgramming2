package LOOPS;
import java.util.Scanner;
public class oddnumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            if(i%2!=0){
                System.out.println(i);
            }
        }
    }
}
