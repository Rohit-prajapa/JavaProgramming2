package WHILELOOPS;
import java.util.Scanner;
public class dowhileloop {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number : ");
        n=sc.nextInt();
        int i=12;
        do{
            System.out.println(i);
            i++;
        }while(i<=n);
    }
}
