package ARRAY2D;
import java.util.Scanner;
public class reversematrix {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of row:");
        n=sc.nextInt();

        int m;
        System.out.print("enter the number of column:");
        m=sc.nextInt();

        int[][] arr= new int[n][m];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("reverse matrix is : ");
        for(int i=0; i<arr.length; i++){
            for(int j=arr[0].length-1; j>=0; j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
