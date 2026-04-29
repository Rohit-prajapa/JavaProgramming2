package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class divisiblrby5or3 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        if(n%5==0 || n%3==0){
            System.out.println("it is divisible by 5 or 3");
        }
        else{
            System.out.println("it is not divisiblr by 5 or 3 ");
        }
    }
}
