package ARRAY2;
import java.util.Scanner;
public class basic2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
       int[] arr={3,4,5,90,65,67,87};
        System.out.println(arr[0]);
        System.out.println(arr[4]);
        arr[4]=69;
        System.out.println(arr[4]);
       for(int i=0; i<arr.length; i++){
           System.out.print(arr[i]+" ");
       }
    }
}
