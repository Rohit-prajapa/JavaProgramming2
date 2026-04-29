package RECURSION;
import java.util.Scanner;
public class RecursiononArray {
    public static void recprint(int[] arr, int idx){
        if(idx==arr.length) return;
        System.out.println(arr[idx]);
        recprint(arr,idx+1);
    }

    static void main() {
        int[] arr={5,3,6,7,9,2,10,19};
        recprint(arr,0);
    }
}
