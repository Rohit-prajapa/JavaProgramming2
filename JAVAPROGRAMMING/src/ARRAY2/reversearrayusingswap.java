package ARRAY2;
import java.util.Scanner;
public class reversearrayusingswap {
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
        int i=0;
        int j=arr.length-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int k=0; k<arr.length; k++){
            System.out.print(arr[k]+" ");
        }
    }
}
