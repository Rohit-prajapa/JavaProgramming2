package ARRAY2;
import java.util.Scanner;
public class productofelement {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" number");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int p=1;
        for(int i=0; i<arr.length; i++){
            p=p*arr[i];
        }
        System.out.println("the product of the given element is "+p);
    }
}
