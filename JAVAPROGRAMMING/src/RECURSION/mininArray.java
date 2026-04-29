package RECURSION;
import java.util.Scanner;
public class mininArray {
    public static int minvalue(int[] arr, int idx, int min){
        if(idx==arr.length) return min;
        if(arr[idx]<min){
            min=arr[idx];
        }
        return minvalue(arr,idx+1,min);
    }
    static void main() {
        int[] arr={56,43,78,91,87,23,88,81,98};
        int min=Integer.MAX_VALUE;
        System.out.println(minvalue(arr,0,min));
    }
}
