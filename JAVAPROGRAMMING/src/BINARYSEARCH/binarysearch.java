package BINARYSEARCH;
import java.util.Scanner;
public class binarysearch {
    public static int binarysearch1(int[] arr, int target){
        int n=arr.length;
        int low=0, high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]>target){
                high=mid-1;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else return mid;
        }
        return -1;
    }
    static void main() {
        int[] arr={56,89,45,78,90,34,42,510,887,657,439,67};
        int target=34;
       int index= binarysearch1(arr,target);
        System.out.println(index+" ");
    }
}
