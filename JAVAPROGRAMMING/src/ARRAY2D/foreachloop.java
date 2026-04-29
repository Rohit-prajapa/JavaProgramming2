package ARRAY2D;
import java.util.Scanner;
public class foreachloop {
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
            for(int ele: arr[i]){
                System.out.print(ele+" ");
            }
            System.out.println();
        }

    }
}
