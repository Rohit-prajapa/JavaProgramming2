package SORTINGINJAVA;
import java.util.Scanner;
public class selectionsort2 {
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
        int max=Integer.MIN_VALUE;
        int maxIdx=-1;
        for(int j=i; j<n; j++) {
            if (arr[j] > max) {
                max = arr[j];
                maxIdx = j;
            }
        }
        int temp=arr[i];
        arr[i]=arr[maxIdx];
        arr[maxIdx]=temp;
        }
        System.out.println();
       print(arr);
    }
}
