package SORTINGINJAVA;
import java.util.Scanner;
public class twosum {
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
    }
    static void main() {
        int[] arr = {0, -1, 2, -3, 1};
        print(arr);
        int target = -2;
        boolean flag=false; // target not found
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==target){
                    flag=true; // target found
                    break;
                }
            }
        }
        System.out.println();
        if(flag==false) System.out.println("not equat to target: ");
        else System.out.println("target find: ");
    }
}
