package PATTERNPRINTING2;
import java.util.Scanner;
public class oddnumbertriangle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=(2*i-1); j+=2){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
