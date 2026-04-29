package ARRAY2;
import java.util.Scanner;
public class reverrsesomelementinarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int i=3;
        int j=7;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
