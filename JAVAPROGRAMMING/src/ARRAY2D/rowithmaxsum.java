package ARRAY2D;
import java.util.Scanner;
public class rowithmaxsum {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column: ");
        m=sc.nextInt();

        int[][] arr= new int[n][m];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int maxsum=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            int sum=0;
            for(int j=0; j<arr[0].length; j++){
                sum=sum+arr[i][j];
            }
            if(sum>maxsum){
                maxsum=sum;
            }
        }
        System.out.println("mxsum sum is :"+maxsum);
    }

}
