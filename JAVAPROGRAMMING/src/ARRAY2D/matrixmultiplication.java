package ARRAY2D;
import java.util.Scanner;
public class matrixmultiplication {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the row of A: ");
        n=sc.nextInt();

        int m;
        System.out.print("enter the number of column A : ");
        System.out.println("enter the number of row of B: ");
        m=sc.nextInt();

        int p;
        System.out.println("enter the column of B: ");
        p=sc.nextInt();

        int[][] arr= new int[n][m];
        int[][] brr= new int[m][p];

        System.out.println("enter the element A matrix: ");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter the element in matrix B ");
        for(int i=0; i<m; i++){
            for(int j=0; j<p; j++){
                brr[i][j]=sc.nextInt();
            }
        }
        int[][] crr= new int[m][p];
        for(int i=0; i<m; i++) {
            for (int j = 0; j < p; j++) {
                for (int k = 0; k < m; k++) {
                    crr[i][j] += arr[i][k] * brr[k][j];
                }
            }
        }
        for(int i=0; i<m; i++){
            for(int j=0; j<p; j++){
                System.out.print(crr[i][j]+" ");
            }
            System.out.println();
        }
        }
    }

