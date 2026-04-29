package ARRAYINONESHORT;
import java.util.Scanner;
public class findingelementinarray {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        int x=36;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                System.out.println("find the number: ");
            }
            else{
                System.out.println(arr[i]+" ");
            }
        }
    }
}
