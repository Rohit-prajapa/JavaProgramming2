package MULTIDIMENSTIONALARRAY;
import java.util.Scanner;
public class maxofallrow {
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
      int mx=Integer.MIN_VALUE;
      int rowindex=-1;
        for(int i=0; i<arr.length; i++){
            int sum=0;
            for(int j=0; j<arr[0].length; j++){
                sum=sum+arr[i][j];
            }
            if(sum>mx) mx=sum;
            rowindex=i;
        }
        System.out.println("index number is "+rowindex+" "+"mx is: "+mx);

    }
}
