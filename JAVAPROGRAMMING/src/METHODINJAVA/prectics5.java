package METHODINJAVA;
import java.util.Scanner;
public class prectics5 {
    public static void change(int n){
        n=10;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        System.out.println(n);
        change(n);
        System.out.println(n);
    }
}
