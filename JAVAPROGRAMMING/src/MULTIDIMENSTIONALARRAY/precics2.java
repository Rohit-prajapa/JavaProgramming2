package MULTIDIMENSTIONALARRAY;
import java.util.Scanner;
public class precics2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.print("enter the number of column: ");
        m=sc.nextInt();

        int[][] arr= new int[n][m];

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }

        System.out.println();
        int min=Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            int mx=Integer.MIN_VALUE;
            for(int j=0; j<arr[0].length; j++){
                if(arr[i][j]>mx) mx=arr[i][j];
            }
            System.out.println(mx);
          if(min>mx) min=mx;

        }
        System.out.println("the min in all max element in row is :"+min);
    }
}
