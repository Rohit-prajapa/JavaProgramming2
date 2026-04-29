package METHODINJAVA;
import java.util.Scanner;
public class basic {
    public static void print(int n){
        for(int i=1; i<=n; i++)
            System.out.println("hello world: ");
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        System.out.println("hello world: ");
        print(n);
    }
}
