package MULTIDIMENSTIONALARRAY;
import java.util.Scanner;
public class minelement {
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
            for(int j=0; j<arr[0].length; j++){
                if(arr[i][j]<min) min=arr[i][j];
            }
        }
        System.out.println("the minimum element is :"+min);
    }
}
