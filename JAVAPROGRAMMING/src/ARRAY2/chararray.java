package ARRAY2;
import java.util.Scanner;
public class chararray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of element: ");
        n=sc.nextInt();

        char[] arr= new char[n];
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.next().charAt(0);
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
