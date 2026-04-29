package ARRAY2;
import java.util.Scanner;
public class smax2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int mx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>mx ) mx=arr[i];
        }
        int smx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>smx && arr[i]!=mx)
                smx=arr[i];
        }
        System.out.println("the smax is :"+smx);
    }
}
