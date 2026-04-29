package ARRAY2D;
import java.util.Scanner;

public class rotatematrixby90degree2{
    static void main() {
        Scanner sc = new Scanner(System.in);

        int n, m;
        System.out.print("enter the number of row: ");
        n = sc.nextInt();
        System.out.print("enter the number of column: ");
        m = sc.nextInt();

        int[][] arr = new int[n][m];

        // input
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                arr[i][j] = sc.nextInt();

        // 1. transpose
        int[][] trans = new int[m][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                trans[j][i] = arr[i][j];

        // 2. reverse each row of transpose
        for (int i = 0; i < m; i++) {
            int start = 0, end = n - 1;
            while (start < end) {
                int temp = trans[i][start];
                trans[i][start] = trans[i][end];
                trans[i][end] = temp;
                start++;
                end--;
            }
        }

        // 3. print rotated matrix
        System.out.println("rotate matrix by 90 degree is:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(trans[i][j] + " ");
            }
            System.out.println();
        }
    }
}
