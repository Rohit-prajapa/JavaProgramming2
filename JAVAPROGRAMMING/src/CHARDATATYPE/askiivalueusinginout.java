package CHARDATATYPE;
import java.util.Scanner;
public class askiivalueusinginout {
    static void main() {
        Scanner sc=new Scanner(System.in);
        char ch;
        System.out.println("enter the character : ");
        ch=sc.next().charAt(0);
        int b=(char)ch;
        System.out.println("the character is " +b);
    }
}
