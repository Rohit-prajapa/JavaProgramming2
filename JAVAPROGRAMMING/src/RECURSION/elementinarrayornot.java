package RECURSION;
import java.util.Scanner;
public class elementinarrayornot {
    public static boolean exits(int[] arr, int idx, int ele){
        if(idx==arr.length) return false;
        if(arr[idx]==ele) return true;
        return exits(arr,idx+1,ele);
    }
    static void main() {
        int[] arr={56,43,78,91,87,23,88,81,98};
        int ele=123;
        System.out.println(exits(arr,0,ele));
    }
}
