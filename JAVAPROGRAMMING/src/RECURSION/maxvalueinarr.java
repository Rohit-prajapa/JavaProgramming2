package RECURSION;
import java.util.Scanner;
public class maxvalueinarr {
    public static int maxvalue(int[] arr, int idx, int max){
        if(idx==arr.length) return max;
        if(arr[idx]>max){
            max=arr[idx];
        }
        return maxvalue(arr,idx+1,max);
    }
    static void main() {
        int[] arr={56,43,78,91,87,23,88,81,98};
        int max=Integer.MIN_VALUE;
        System.out.println(maxvalue(arr,0,max));
    }
}
