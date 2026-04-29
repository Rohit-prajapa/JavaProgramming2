package ARRAY2;
import java.util.Arrays;
import java.util.Scanner;
public class sallowcopyanddeepcopy {
    static void main() {
        int[] arr={10,20,30,40};
        int[] brr= Arrays.copyOf(arr, arr.length); // deep copy
        System.out.println(brr[0]);
    }
}
