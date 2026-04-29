package DYNAMNICPROGRAMMING;

import java.util.Arrays;

public class CustomSorting {
    static void main() {
        int[] arr={3,1,9,2,8,6,4,7};
        Arrays.sort(arr);
        print(arr);
    }

    private static void print(int[] arr) {
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
