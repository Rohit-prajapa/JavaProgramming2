package LOOPSINONESHORT;
import java.util.Scanner;
public class prectics9 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int i=1;
        int j=n;
        while(i<=j){
            System.out.print(i+" ");
            if(i!=j){
                System.out.print(j+" ");
            }
            i++;
            j--;
        }

    }
}
