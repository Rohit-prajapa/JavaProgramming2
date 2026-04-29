package ARRAYINONESHORT;
import java.util.Scanner;
public class reverseofarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int[] arr={10,20,30,40,50};
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int i=arr.length-1; i>=0; i--){
            System.out.print(arr[i]+" ");
        }
    }
}
