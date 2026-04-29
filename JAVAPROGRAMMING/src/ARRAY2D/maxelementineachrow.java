package ARRAY2D;
import java.util.Scanner;
public class maxelementineachrow {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column: ");
        m=sc.nextInt();

        int minofmax=Integer.MAX_VALUE;

        int[][] arr= new int[n][m];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0; i<arr.length; i++){
            int max=Integer.MIN_VALUE;
            for(int j=0; j<arr[0].length; j++){
                if(arr[i][j]>max){
                    max=arr[i][j];
                }
            }
            System.out.println("max element is : "+max);
            if(max<minofmax){
                minofmax=max;
            }
        }
        System.out.println("min of max is :"+minofmax);
    }
}
