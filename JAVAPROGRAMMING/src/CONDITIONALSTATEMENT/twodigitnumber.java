package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class twodigitnumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        if(n>=10 && n<100){
            System.out.println("it is a two digit number ");
        }
        else{
            System.out.println("it is not a three digit number");
        }

    }
}
