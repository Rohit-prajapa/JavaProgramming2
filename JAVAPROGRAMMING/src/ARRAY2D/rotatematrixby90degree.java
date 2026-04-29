package ARRAY2D;
import java.util.Scanner;
public class rotatematrixby90degree {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("enter the number of row: ");
        n = sc.nextInt();

        int m;
        System.out.print("enter the number of column: ");
        m = sc.nextInt();

        int[][] arr = new int[n][m];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        int[][] brr = new int[m][n];
      for(int j=0; j<arr[0].length; j++){
          for(int i=0; i<arr.length; i++){
              brr[j][i]=arr[i][j];
          }
      }
        for(int i=0; i<arr.length; i++){
            int start=0, end=arr[0].length-1;
            while(start<end){
                int temp=brr[i][start];
                brr[i][start]=brr[i][end];
                brr[i][end]=temp;
                start++;
                end--;
            }
        }
        System.out.println("rotate by 90 degree ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(brr[i][j] + " ");
            }
            System.out.println();
        }

    }
}
