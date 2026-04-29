package ARRAYINONESHORT;
import java.util.Scanner;
public class takinginput {
   public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the element of array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
       System.out.println("Enter " + n + " elements:");
        for(int i=0; i<arr.length; i++){
           arr[i]=sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
