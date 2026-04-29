package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class absolutevalue {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();
        if(n>0){
            System.out.println("the absolute value is :" +n);
        }
        else{
            n=n*(-1);
            System.out.println("the absolute value is :" +n);
        }
    }
}
