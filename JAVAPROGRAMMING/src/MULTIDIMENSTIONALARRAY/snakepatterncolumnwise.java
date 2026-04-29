package MULTIDIMENSTIONALARRAY;
import java.util.Scanner;
public class snakepatterncolumnwise {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.print("enyter the number of column: ");
        m=sc.nextInt();

        int[][] arr= new int[n][m];

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int j=0; j<arr[0].length; j++){
            if(j%2==0){
                for(int i=0; i<arr.length; i++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
            else{
                for(int i=arr.length-1; i>=0; i--){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
}
