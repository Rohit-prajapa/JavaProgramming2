package ARRAYINONESHORT;
import java.util.Scanner;
public class prectics {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the no of element in array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            if(arr[i]<35){
                System.out.println("Index " + i + " = " + arr[i]);
            }
            else{
                System.out.println(arr[i]+" ");
            }
        }
    }
}
