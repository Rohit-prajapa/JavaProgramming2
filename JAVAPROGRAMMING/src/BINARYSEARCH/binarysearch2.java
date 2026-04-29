package BINARYSEARCH;
import java.util.Scanner;
public class binarysearch2 {
    public static int binarysearch(int[] arr, int target){
        int n=arr.length;
        int low=0, high=n-1;
        int index=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]>target){
                high=mid-1;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                index=mid;
                high=mid-1;
            }
        }
        return index;
    }
    static void main() {
        int[] arr={1,1,2,2,2,3,4,5,5,5,6,7,8,11};
        int target=5;
        int index=binarysearch(arr, target);
        System.out.println(index+" ");
    }
}
