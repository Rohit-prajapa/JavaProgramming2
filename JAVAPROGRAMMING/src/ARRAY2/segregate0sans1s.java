package ARRAY2;
import java.util.Scanner;
public class segregate0sans1s {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("enter " + n + "element ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int numofzero = 0;
        int numof1s = 0;
        for (int ele : arr) {
            if (ele == 0) numofzero++;
            else numof1s++;
        }
        int i = 0;
        while (numofzero > 0) {
            arr[i] = 0;
            i++;
            numofzero--;
        }
        while (numof1s > 0) {
            arr[i] = 1;
            i++;
            numof1s--;
        }
        System.out.println("Segregated array:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
