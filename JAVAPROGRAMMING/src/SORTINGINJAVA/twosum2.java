package SORTINGINJAVA;
import java.util.Scanner;
import java.util.Arrays;
public class twosum2 {
    static void main() {
        int[] arr={7,0,4,3,2,8,10};
        Arrays.sort(arr);
        int n=arr.length;
        int target=9;
        int j=n-1;
        int i=0;
       while(i<j){
           if((arr[i]+arr[j])==target){
               System.out.println(arr[i]+" "+arr[j]+" "+"="+target);
               break;
           }
           if((arr[i] + arr[j])>target){
               j--;
           }
           else{
               i++;
           }
       }
    }
}
