package RECURSION;
import java.util.Scanner;
public class print1ton {
    public static void print(int x, int n){
        if(x>n) return;
        System.out.print(x+" ");
        print(x+1,n);
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        print(1,n);
    }
}
