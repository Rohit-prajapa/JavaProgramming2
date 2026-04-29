package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class prectics13 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int x;
        System.out.println("enter the value of x: ");
        x=sc.nextInt();

        int y;
        System.out.println("enter the values of y: ");
        y=sc.nextInt();

        if(x==0){
            System.out.println("it lies on y axis : ");
        }
        else if(y==0){
            System.out.println("it lies on x axis : ");
        }
        else if(x==0 && y==0){
            System.out.println("it is origin : ");
        }
        else{
            System.out.println("invalid condition: ");
        }
    }
}
