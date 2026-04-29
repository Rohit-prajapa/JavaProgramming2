package ARRAY2;
import java.util.Scanner;
public class missingvalue {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element");
        n=arr.length+1;
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int total=n*(n+1)/2;
        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum=sum+arr[i];
        }
        int missing=total-sum;
        System.out.println("missing element :"+missing);
    }
}
