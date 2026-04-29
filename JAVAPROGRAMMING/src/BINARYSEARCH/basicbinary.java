package BINARYSEARCH;
import java.util.Scanner;
public class basicbinary {
    public static int binarysearch(int[] arr, int target) {
        int n = arr.length;
        int low = 0, high = n - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] > target) {
                high = mid - 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else return mid;
        }
        return -1;
    }

    static void main() {
        int[] arr={-76,-4,9,28,47,49,510,615,9911,99999};
        int target=510;
        int index=binarysearch(arr, target);
        System.out.println(index+" ");

    }
}
