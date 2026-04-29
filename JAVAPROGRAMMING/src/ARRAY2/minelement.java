package ARRAY2;
import java.util.Scanner;
public class minelement {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of element ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
          int min=Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]<min) min=arr[i];
        }
        System.out.println("minimum element is :"+min);
    }
}
