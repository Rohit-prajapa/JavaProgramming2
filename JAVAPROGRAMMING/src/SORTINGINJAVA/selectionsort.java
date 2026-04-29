package SORTINGINJAVA;
import java.util.Scanner;
public class selectionsort {
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }

    }
    static void main() {
        int[] arr = {8, 4, 1, 9, -3, 6, 5};
        int n=arr.length;
        print(arr);

        for(int i=0; i<n-1; i++){
            int min=Integer.MAX_VALUE;
            int minIdx=-1;
            for(int j=i; j<n; j++){
                if(arr[j]<min){
                    min=arr[j];
                    minIdx=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[minIdx];
            arr[minIdx]=temp;
        }
        System.out.println();
        print(arr);
    }
}
