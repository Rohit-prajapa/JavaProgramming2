package LOOPS;
import java.util.Scanner;
public class prime2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();

        boolean flag=false; // means prime
        for(int i=2; i<n; i++){
            if(n%i==0){
                flag=true; // means composite
                break;
            }
        }
        if(n==1){
            System.out.println("neither prime nor composite : ");
        }
        else if(flag == false){
            System.out.println("it is a prime number : ");
        }
        else{
            System.out.println("it is a composite number : ");
        }
    }
}
