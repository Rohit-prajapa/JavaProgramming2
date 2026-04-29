package ARRAYINONESHORT;
import java.util.Scanner;
public class rotatearray {
    public static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int[] arr={10,20,40,56,65,43,26,76};
        print(arr);
        int n=arr.length;
        int i=0, j=n-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;


        }
        print(arr);

    }

}
