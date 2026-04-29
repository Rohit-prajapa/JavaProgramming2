package LOOPS;
import java.util.Scanner;
public class primenumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();

        boolean flag=false; // prime number
        for(int i=2; i<n; i++){
            if(n%i==0){
                flag=true; // composite
                break;
            }
        }
        if(flag==false){
            System.out.println("it is prime number :");
        }
        if(flag == true){
            System.out.println("it is composite number: ");
        }

    }
}
