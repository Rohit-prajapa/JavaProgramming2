package LOOPSINONESHORT;
import java.util.Scanner;
public class prectics {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            if(i%3==0){
                System.out.print(i+" ");
            }
        }
    }
}
