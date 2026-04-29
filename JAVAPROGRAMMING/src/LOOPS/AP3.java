package LOOPS;
import java.util.Scanner;
public class AP3 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
//        for(int i=4; i<=3*n+1; i=i+3){
//            System.out.print(i+" ");
//        }
        int a=4;
        for(int i=1; i<=n; i++){
            System.out.print(a+" ");
            a=a+3;
        }
    }
}
