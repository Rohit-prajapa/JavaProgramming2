package ARRAYINONESHORT;
import java.util.Scanner;
public class minvalueinarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the no of elementin array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+n+" element");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int min=arr[0];
        for(int i=0; i< arr.length; i++){
            if(min>arr[i]) min=arr[i];
        }
        System.out.println("the minimum value in the given array is "+min);
    }
}
