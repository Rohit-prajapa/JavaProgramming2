package ARRAYINONESHORT;
import java.util.Scanner;
public class passingarraytomethos {
    public static void change(int[] arr){
        arr[3]=98;
    }
    static void main() {
        int[] arr={10,20,40,30,56};
        System.out.println(arr[3]);
       change(arr);
        System.out.println(arr[3]);
    }
}
