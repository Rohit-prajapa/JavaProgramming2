package RECURSION;
import java.util.Scanner;
public class recursion2 {
    public static void recprint(int[] arr, int idx){
        if(idx==arr.length) return;
        System.out.print(arr[idx]+" ");
        recprint(arr, idx+1);
    }
    static void main() {
        int[] arr={3,6,8,9,2,10,16,18};
        recprint(arr,0);
    }
}
