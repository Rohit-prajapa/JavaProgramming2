package BINARYSEARCH;
import java.util.Scanner;
public class peakelementinarray {
    static void main() {
        int[] arr={-1,0,2,5,6,8,6,3};
        for(int i=0; i<arr.length-1;i++){
            if(arr[i]>arr[i+1] && arr[i]>arr[i-1]){
                System.out.println("index is: "+" "+i+" ");
            }
        }
    }
}
