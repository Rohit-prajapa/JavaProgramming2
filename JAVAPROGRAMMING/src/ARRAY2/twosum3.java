package ARRAY2;
import java.util.Scanner;
public class twosum3 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int target;
        System.out.println("enter the target element: ");
        target=sc.nextInt();

        int[] arr= new int[n];

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==target){
                    System.out.println("index: "+i+" "+j+" ");
                }
            }
        }
    }
}
