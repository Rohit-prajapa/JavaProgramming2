package SORTINGINJAVA;
import java.util.Scanner;
public class moveallzerotoend {
    static void main() {
        int[] arr = {1, 2, 0, 4, 3, 0, 5, 0};
        int n=arr.length;
        int count=0;
        for(int i=0; i<n; i++){
            if(arr[i]!=0){
                arr[count]=arr[i];
                count++;
            }
        }
        while(count<n){
            arr[count]=0;
            count++;
        }
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
