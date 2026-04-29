package ARRAY2;
import java.util.Scanner;
public class arrayofotherdatatype {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of element: ");
        n=sc.nextInt();

        double[] arr= new double[n];
        System.out.println("enter "+n+" element");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextDouble();
        }

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
