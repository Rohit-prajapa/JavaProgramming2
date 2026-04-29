package CONDITIONALSTATEMENT;
import java.util.Scanner;
public class prectics2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int marks;
        System.out.print("enter the marks of the student : ");
        marks=sc.nextInt();

        if(marks>=90 && marks<=100){
            System.out.println("excellent : ");
        }
        else if(marks>=80 && marks<90){
            System.out.println("very good : ");
        }
        else if(marks>=70 && marks<80){
            System.out.println("good ");
        }
        else if(marks>=60 && marks<70){
            System.out.println("can do better : ");
        }
        else if(marks>=50 && marks<60){
            System.out.println("average");
        }
        else if(marks>=40 && marks<50){
            System.out.println("below average : ");
        }
        else {
            System.out.println("fail");
        }
    }
}
