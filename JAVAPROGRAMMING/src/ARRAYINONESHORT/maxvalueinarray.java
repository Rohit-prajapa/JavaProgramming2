package ARRAYINONESHORT;
import java.util.Scanner;
public class maxvalueinarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the element in array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println(" enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int mx=arr[0];
        for(int i=0; i< arr.length; i++){
           if(mx<arr[i]) mx=arr[i];
        }
        System.out.println("the max of the given element in this array is : "+mx);
    }
}
