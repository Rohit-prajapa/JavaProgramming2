package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class threedigitnumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number : ");
        n=sc.nextInt();
        if(n>=100 && n<1000){
            System.out.println("it is a three digit number : ");
        }
        else{
            System.out.println("it is not a three digit number : ");
        }
    }
}
