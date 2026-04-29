package RECURSION;
import java.util.Scanner;
public class reversearray4 {
    public static void recprint(int[] arr, int idx){
        if(idx==arr.length) return;
        recprint(arr,idx+1);
        System.out.print(arr[idx]+" ");

    }
    static void main() {
        int[] arr={4,5,6,2,3,9,18,19,56};
        recprint(arr,0);
    }
}
