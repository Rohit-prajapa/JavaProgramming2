package LOOPSINONESHORT;
import java.util.Scanner;
public class evennumber1to100 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            if(i%2==0){
                System.out.print(i+" ");
            }
        }
//        for(int i=2; i<=100; i=i+2){
//            System.out.print(i+" ");
//        }
    }
}
