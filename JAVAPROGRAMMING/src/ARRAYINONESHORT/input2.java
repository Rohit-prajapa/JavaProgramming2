package ARRAYINONESHORT;
import java.util.Scanner;
public class input2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element in array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println(" enter "+n+" elements ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            System.out.print((arr[i]*2)+" ");
        }
    }
}
