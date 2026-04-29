package BASICOFJAVA2;
import java.util.Scanner;
public class askiivalue {
    static void main() {
        Scanner sc=new Scanner(System.in);
//        char ch;
//        System.out.print("enter the charcter : ");
//        ch=sc.next().charAt(0);
//
//        int n=(char)ch;
//        System.out.println(n);

       int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();

        char ch=(char)n;
        System.out.println(ch);
    }
}
