package LOOPS;
import java.util.Scanner;
public class tableofn {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number : ");
        n=sc.nextInt();
        for(int i=1; i<=10; i++){
            System.out.print(n*i+" ");
        }
    }
}
