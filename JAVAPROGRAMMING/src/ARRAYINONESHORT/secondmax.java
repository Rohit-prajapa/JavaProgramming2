package ARRAYINONESHORT;
import java.util.Scanner;
public class secondmax {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the no of element in array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int mx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>mx) mx=arr[i];
        }
        System.out.println("the max value in this  array is : "+mx);

        int smx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>smx && arr[i]!=mx) smx=arr[i];
        }
        System.out.println("the smax value in this array is : "+smx);
    }
}
