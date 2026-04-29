package ARRAYINONESHORT;
import java.util.Scanner;
public class reverse2 {
    public static void reverse(int[] brr){
        for(int i=brr.length-1; i>=0; i--){
            System.out.print(brr[i]+" ");
        }
    }

    public static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");

        }
        System.out.println();
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int[] arr={2,3,4,5,67,89,76,34,65,45};
        print(arr);
        reverse(arr);
    }
}
