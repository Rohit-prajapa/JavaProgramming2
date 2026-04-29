package LOOPSINONESHORT;
import java.util.Scanner;
public class primenumber2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        boolean flag=false;  // prime number
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n%i==0){
                flag=true;
                break;
            }
        }
        if(n==1){
            System.out.println("neither prime nor composite:");
        }
        else if(flag==false){
            System.out.println("it is prime number: ");
        }
        else{
            System.out.println("it is composite number: ");
        }
    }
}
