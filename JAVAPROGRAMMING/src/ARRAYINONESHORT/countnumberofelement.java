package ARRAYINONESHORT;
import java.util.Scanner;
public class countnumberofelement {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the element in array: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+n+" element");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int count=0;
        for(int i=0; i<arr.length; i++){
            count++;
        }
        System.out.println("the number of element in the given array is : "+count);
    }
}
