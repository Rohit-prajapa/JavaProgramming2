package ARRAY2;
import java.util.Scanner;
public class missinginarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
       int[] arr={1,2,4,5};
       int n=arr.length+1;

       int total=(n*(n+1))/2;

       int sum=0;
       for(int i=0; i<arr.length; i++){
           sum=sum+arr[i];
       }
       int missing = total-sum;
        System.out.println("missing value is :"+missing);
    }

}
