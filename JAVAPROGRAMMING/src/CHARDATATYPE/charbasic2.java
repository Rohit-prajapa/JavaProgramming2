package CHARDATATYPE;
import java.util.Scanner;
public class charbasic2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        char ch;
        System.out.print("enter the character: ");
        ch=sc.next().charAt(0);

        System.out.println("the character is : " +ch);
    }
}
