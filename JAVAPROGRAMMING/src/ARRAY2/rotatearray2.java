package ARRAY2;
import java.util.Scanner;
public class rotatearray2 {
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
        int d;
        System.out.println("enter the number of rotation :");
        d=sc.nextInt();
        d=d%n;

        reverse(arr,0,d-1);
        reverse(arr,d,n-1);
        reverse(arr,0,n-1);
        System.out.println("rotate array: ");
        for(int x: arr){
            System.out.print(x+" ");
        }
    }
    public static void reverse(int[] arr, int start, int end){
        while(start<end){
            int temp=arr[start];
            arr[start]= arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}

