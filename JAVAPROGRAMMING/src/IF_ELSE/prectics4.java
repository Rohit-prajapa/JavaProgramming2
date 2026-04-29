package IF_ELSE;
import java.util.Scanner;
public class prectics4 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int length;
        System.out.print("enter the length of the rectangle :");
        length=sc.nextInt();

        int breadth;
        System.out.print("enter the breadth of the rectanle: ");
        breadth=sc.nextInt();

        int perimeter=2*(length+breadth);
        int area=length*breadth;

        if(area>perimeter){
            System.out.println("area is greater than perimeter: ");
        }
        else{
            System.out.println("area is smaller than perimeter: ");
        }
    }
}
