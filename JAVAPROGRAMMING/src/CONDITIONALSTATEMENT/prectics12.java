package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class prectics12 {
    static void main() {
        Scanner sc=new Scanner(System.in);

        int x1;
        System.out.println("enter the value of x1: ");
        x1=sc.nextInt();

        int x2;
        System.out.println("enter the value of x2: ");
        x2=sc.nextInt();

        int x3;
        System.out.println("enter the value of x3: ");
        x3=sc.nextInt();

        int y1;
        System.out.println("enter the value of y1: ");
        y1=sc.nextInt();

        int y2;
        System.out.println("enter the value of y2: ");
        y2=sc.nextInt();

        int y3;
        System.out.println("enter the value of y3: ");
        y3=sc.nextInt();

        if(((y2-y1)*(x3-x2))==((y3-y2)*(x2-x1))) {
            System.out.println( " it is exits on staight line: ");
        }
        else{
            System.out.println("not at staight line");
        }

    }
}
