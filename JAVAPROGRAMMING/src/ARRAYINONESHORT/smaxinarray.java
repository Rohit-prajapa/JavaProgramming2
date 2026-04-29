package ARRAYINONESHORT;
import java.util.Scanner;
public class smaxinarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element in array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+n+" element");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int mx=arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]>mx) mx=arr[i];
        }
        System.out.println("the max of element is : "+mx);
        System.out.println();

        int smx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>smx && arr[i]!=mx) smx=arr[i];
        }
        System.out.println("the smax of element is : "+smx);
    }
    }


