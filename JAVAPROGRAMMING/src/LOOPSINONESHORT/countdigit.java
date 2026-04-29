package LOOPSINONESHORT;
import java.util.Scanner;
public class countdigit {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        if(n==0) n=9;
        int count=0;
        while(n!=0){
            n=n/10;
            count++;
        }
        System.out.println("the number of digit is "+count);
    }
}
