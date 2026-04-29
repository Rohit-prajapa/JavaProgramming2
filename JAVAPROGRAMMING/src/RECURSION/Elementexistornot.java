package RECURSION;
import java.util.Scanner;
public class Elementexistornot {
    public static boolean exits(int[] arr, int idx, int ele){
        if(idx==arr.length) return false;
        if(arr[idx]==ele) return true;
        return exits(arr,idx+1,ele);
    }
    static void main() {
        int[] arr={34,12,17,45,53,99,76,18,51};
        int ele=76;
        System.out.println(exits(arr,0,ele));
    }
}
