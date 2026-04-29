package LOOPSINONESHORT;
import java.util.Scanner;
public class AP {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of term: ");
        n=sc.nextInt();

        for(int i=2; i<=(3*n-1); i=i+3){
            System.out.print(i+" ");
        }
    }
}
