package STRINGINJAVA;
import java.util.Scanner;
public class countdigit {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        String str=Integer.toString(n);
        System.out.println(str.length());
    }
}
