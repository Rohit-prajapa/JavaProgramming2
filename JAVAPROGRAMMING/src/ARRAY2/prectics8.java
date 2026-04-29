package ARRAY2;
import java.util.Arrays;
import java.util.Scanner;
public class prectics8 {
    static void main() {
        int[] arr={10,20,30,40,50};
        int[] brr= Arrays.copyOf(arr,arr.length);
        for(int i=0; i<brr.length; i++){
            System.out.print(brr[i]+" ");
        }
    }
}
