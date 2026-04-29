package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class prectics4 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        if(n%5==0 || n%3==0){
            if(n%15!=0){
                System.out.println("it is divisible by 5 or 3 but not divisible by 15");
            }
            else {
                System.out.println("not matching condition : ");
            }
        }
        else{
            System.out.println("not matching the condition : ");
        }
    }
}
