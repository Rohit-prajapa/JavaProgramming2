package ARRAY2;
import java.util.Scanner;
public class reversearray2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element ");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int i=n-1; i>=0; i--){
            System.out.print(arr[i]+" ");
        }
    }
}
