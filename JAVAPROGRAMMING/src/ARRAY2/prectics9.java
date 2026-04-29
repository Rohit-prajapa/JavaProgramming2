package ARRAY2;
import java.util.Scanner;
public class prectics9 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of element: ");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter "+n+" element: ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            if(i%2!=0){
                System.out.print(arr[i]*2+" ");
            }
            else{
                System.out.print((arr[i]+10)+" ");
            }
        }
    }
}
