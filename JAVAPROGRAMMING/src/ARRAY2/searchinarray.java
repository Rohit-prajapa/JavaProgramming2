package ARRAY2;
import java.util.Scanner;
public class searchinarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of element: ");
        n=sc.nextInt();

        int x;
        System.out.println("enter the element to search");
        x=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }


        for(int i=0; i<arr.length; i++){
            if(arr[i]==x) System.out.println("found ");
            else System.out.print(arr[i]+" ");
        }
    }
}
