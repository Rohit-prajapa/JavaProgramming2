package RECURSION;
import java.util.Scanner;
public class HCF {
    public static int hcf(int a, int b){
        int hcf=1;
        for(int i=1; i<=a && i<=b; i++){
                if(a%i==0 && b%i==0){
                    hcf=i;
            }
        }
        return hcf;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the 1st number : ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number : ");
        b=sc.nextInt();
        int c=hcf(a,b);
        System.out.println(c+" ");
    }
}
