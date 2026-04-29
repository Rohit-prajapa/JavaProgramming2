package LOOPS;
import java.util.Scanner;
public class prectics6 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("entre the number : ");
        n=sc.nextInt();
        int hf=1;
        for(int i=n-1; i>=1; i--){
            if(n%i==0) {
                hf = i;
                break;
            }
        }
        System.out.println(hf);
    }
}
