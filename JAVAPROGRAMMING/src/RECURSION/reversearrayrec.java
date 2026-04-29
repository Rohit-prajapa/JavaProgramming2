package RECURSION;
import java.util.Scanner;
public class reversearrayrec {
    public static void recprint(int[] arr, int idx){
        if(idx<0) return;
        System.out.print(arr[idx]+" ");
        recprint(arr,idx-1);
    }
    static void main() {
        int[] arr={5,3,6,7,9,2,10,19};
        int n=arr.length;
        recprint(arr,n-1);
    }
}
