package SORTINGINJAVA;
import java.util.Scanner;
public class sortarray2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int i=0; i<arr.length-1; i++){
            if(arr[i]>arr[i+1]){
                System.out.println("false ");
                break;
            }
        }
        System.out.println("true ");
    }
}
