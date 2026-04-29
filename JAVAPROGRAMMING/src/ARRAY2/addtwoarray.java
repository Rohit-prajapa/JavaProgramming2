package ARRAY2;
import java.util.Scanner;
public class addtwoarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the number of element in array one ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the number of element in array 2nd ");
        b=sc.nextInt();

        int[] arr= new int[a];
        int[] brr= new int[b];
        System.out.println("enter "+a+" element in array one: ");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter "+b+" element in array 2nd");
        for(int i=0; i<brr.length; i++){
            brr[i]=sc.nextInt();
        }
        int max = Math.max(a, b);   // bigger array length
        int[] sumArr = new int[max];

        int i = a - 1;
        int j = b - 1;
        int k = max - 1;

        // add from last
        while (k >= 0) {
            int x = (i >= 0) ? arr[i] : 0;
            int y = (j >= 0) ? brr[j] : 0;

            sumArr[k] = x + y;

            i--;
            j--;
            k--;
        }
        System.out.println("Sum of two arrays:");
        for (int val : sumArr) {
            System.out.print(val + " ");
        }

    }
}
