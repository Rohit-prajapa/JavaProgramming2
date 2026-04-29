package LOOPSINONESHORT;
import java.util.Scanner;
public class compositivenumber2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        for(int i=2; i<=n/2; i++){
            if(n%i==0){
                System.out.println("it is composite number: ");
                break;
            }
        }
    }
}
