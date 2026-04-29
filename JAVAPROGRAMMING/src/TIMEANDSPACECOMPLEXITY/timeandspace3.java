package TIMEANDSPACECOMPLEXITY;
import java.util.Scanner;
public class timeandspace3 {
    static void main() {
        Scanner sc=new Scanner(System.in);
       int[] brr={5,1,3,4,2,4};
        int sum=0;
        for(int i=0; i<brr.length; i++){
            sum=sum+brr[i];
        }
        int sum1=5*(5+1)/2;
        System.out.println(sum-sum1);
    }
}
