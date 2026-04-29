package ARRAY2;
import java.util.Arrays;
import java.util.Scanner;
public class sort2 {
    public static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void main() {
        int[] arr={10,30,40,24,-56,-2,-90,98,12,24,87};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }
}
