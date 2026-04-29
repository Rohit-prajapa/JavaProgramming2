package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class leapyear {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the year");
        n=sc.nextInt();
        if((n%4==0 && n%100!=0) || (n%400==0)){
            System.out.println("it is a leap year");
        }
        else{
            System.out.println("it is not a leap year");
        }
    }
}
