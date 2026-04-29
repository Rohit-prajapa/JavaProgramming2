package RECURSION;
import java.util.Scanner;
public class print1ton2 {
    static int n;
    public static void print(int x){
        if(x>n) return;
        System.out.print(x+" ");
        print(x+1);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number: ");
        n=sc.nextInt();
        print(1);
    }
}
