package SORTINGINJAVA;
import java.util.Scanner;
public class bubblesortreverse {
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    static void main() {
        int[] arr={2,5,1,8,7,9,4,3,8,5,11,18,13,12};
        int n=arr.length;
        print(arr);
        for(int j=0; j<n-1; j++) {
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] < arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
        print(arr);
    }
}
