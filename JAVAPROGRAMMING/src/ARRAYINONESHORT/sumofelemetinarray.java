package ARRAYINONESHORT;
import java.util.Scanner;
public class sumofelemetinarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the element in array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println(" enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0; i<arr.length; i++){
           sum=sum+arr[i];
        }
        System.out.println("the sum of the element is : "+sum);

    }
}
