package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class areaofrectangle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int length;
        System.out.println("enter the length of the rectangle : ");
        length=sc.nextInt();

        int breadth;
        System.out.println("enter the breadth of the rectangle : ");
        breadth=sc.nextInt();

        int a=length*breadth;
        int p=2*(length+breadth);
        if(a>p){
            System.out.println("area is greater than perimeter :");
        }
        else if(p>a){
            System.out.println("perimeter is greater than area :");
        }
        else{
            System.out.println("area is equal to perimeter");
        }
    }
}
