package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class prectics {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int length;
        System.out.println("enter the length of square : ");
        length=sc.nextInt();

        int breadth;
        System.out.println("enter the breadth of the square : ");
        breadth=sc.nextInt();

        if((length*breadth)==(length*length)){
            System.out.println("it is a square : ");
        }
        if((length*breadth)!=(length*length)){
            System.out.println("it is not a square : ");
        }
    }
}
