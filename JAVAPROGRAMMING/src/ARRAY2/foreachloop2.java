package ARRAY2;
import java.util.Scanner;
public class foreachloop2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("element "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        for(int ele: arr){
            System.out.println(ele);
        }
    }
}
