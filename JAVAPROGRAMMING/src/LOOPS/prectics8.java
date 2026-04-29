package LOOPS;
import java.util.Scanner;
public class prectics8 {
    static void main() {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.println("enter the number : ");
         n=sc.nextInt();

        boolean flag=false; // means prime
        for(int i=2; i<n; i++){
            if(n%i==0){
                flag=true;
                break;
            }
        }
        if(n==1){
            System.out.println("neither prime nor compositr");
        }
        else if(flag==false){
            System.out.println("it is a prime number : ");
        }
        else{
            System.out.println("it is not a prime number : ");
        }
    }
}
