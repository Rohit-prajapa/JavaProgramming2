package ARRAY2;
import java.util.Arrays;
import java.util.Scanner;
public class sortarraybuiltin {
    public static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void main() {
        int[] arr={45,20,56,-4,-28,58,98,87};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }
}
