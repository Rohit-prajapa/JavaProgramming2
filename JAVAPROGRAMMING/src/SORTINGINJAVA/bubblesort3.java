package SORTINGINJAVA;
import java.util.Scanner;
public class bubblesort3 {
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    static void main() {
        int[] arr={3,4,1,2,8,9,4,5,6,8,7};
        int n=arr.length;
        print(arr);
        int swap=0;
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swap++;
                }
            }
            if(swap==0) break;
        }
        print(arr);
    }
}
