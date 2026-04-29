package RECURSION;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Mergesort {
    public static void merge(int[] a, int[] b, int[] c){
        int i=0,j=0, k=0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j])  c[k++]=a[i++];
                else {
                    c[k++]=b[j++];
            }
         }
        while(i<a.length)  c[k++]=a[i++];
        while(j<b.length) c[k++]=b[j++];
    }
    public static void mergesort(int[] arr){
        int n=arr.length;
        if(n==1) return;
        // create 2 new empty array of size n/2
        int[] a= new int[n/2];
        int[] b=new int[n-n/2];
        // Copypaste arr into a and b such that first n element goes to n and n-1 element goes to b
        int idx=0;
        for(int i=0; i<a.length; i++){
            a[i]=arr[idx];
            idx++;
        }
        for(int i=0; i<b.length; i++){
            b[i]=arr[idx];
            idx++;
        }
        // step-3 magic
        mergesort(a);
        mergesort(b);
        // step-4 merge 'a' and 'b' into arr
        merge(a,b,arr);
    }
    static void main() {
        int[] arr={5,2,8,4,1,6,7,3,-3,-9,56,98,24,87,-99};
        mergesort(arr);
        for(int ele: arr){
            System.out.print(ele+" ");
        }
    }
    public static void swap(int[] arr, int i, int idx){
        int temp=arr[i];
        arr[i]=arr[idx];
        arr[idx]=temp;
    }
public int[] findErrorNums(int[] arr) {
        int n=arr.length;
        int i=0;
        while(i<n){
            int idx=arr[i]-1;
            if(arr[i]==i+1 || arr[idx]==arr[i]) i++;
            else{
                swap(arr,i,idx);
            }
        }
        for(i=0; i<n; i++){
            if(arr[i]!=i+1) return new int[]{arr[i],i+1};
        }
    return new int[]{-1,-1};
}

}


// public ArrayList<Integer> findDuplicates(int[] arr) {
//        ArrayList<Integer> ans= new ArrayList<>();
//        int n=arr.length;
//        int i=0;
//        while(i<n){
//            int idx=arr[i]-1;
//            if(arr[i]==i+1 || arr[idx]==arr[i]) i++;
//            else{
//                swap(arr,i,idx);
//            }
//        }
//        for(i=0; i<n; i++){
//            if(arr[i]!=i+1) ans.add(arr[i]);
//        }
//        return ans;
//    }

////    public List<Integer> findDisappearedNumbers(int[] arr) {
////        List<Integer> ans= new ArrayList<>();
////        int n=arr.length;
////        int i=0;
////        while(i<n){
////            int idx=arr[i]-1;
////            if(arr[i]==i+1 || arr[idx]==arr[i]) i++;
////            else{
////                swap(arr,i,idx);
////            }
////        }
////        for(i=0; i<n; i++){
////            if(arr[i]!=i+1) ans.add(i+1);
////        }
////        return ans;
////    }
