package ARRAY2;
import java.util.Scanner;
public class wavearray {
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
         for(int i=0; i<arr.length-1; i=i+2){
             int temp=arr[i];
             arr[i]=arr[i+1];
             arr[i+1]=temp;
         }
        System.out.println("wave array is :");
         for(int ele: arr){
             System.out.print(ele+" ");
         }
    }
}
