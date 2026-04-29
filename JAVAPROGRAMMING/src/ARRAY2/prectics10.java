package ARRAY2;
import java.util.Scanner;
public class prectics10 {
    public static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of element: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element ");
        for(int i=0; i<arr.length; i++)
            arr[i]=sc.nextInt();
          print(arr);

        for(int i=0; i<arr.length; i++){
            if(i%2!=0) arr[i]=arr[i]*2;
            else arr[i]=arr[i]+10;
        }
        print(arr);
    }
}
