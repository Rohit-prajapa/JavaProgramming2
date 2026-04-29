package MULTIDIMENSTIONALARRAY;
import java.util.Scanner;
public class productof2d {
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
        int product=1;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                product=product*arr[i][j];
            }
        }
        System.out.print("the product of all element is :"+product);

    }
}
