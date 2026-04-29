package BINARYSEARCH;

public class binarysearchdecresingorderarray {
    public static int binarysearch(int[] arr, int target){
        int n=arr.length;
        int low=0, high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]>target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return -1;
    }
    static void main() {
        int[] arr = {10,9,8,7,6,5,4,3,2,1};
        int target = 3;

        int index = binarysearch(arr, target);
        System.out.println(index);
    }
}
