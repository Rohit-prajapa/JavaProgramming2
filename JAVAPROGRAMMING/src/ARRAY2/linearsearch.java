package ARRAY2;
import java.util.Scanner;
public class linearsearch {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int x;
        System.out.println("enter the element to search: ");
        x=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        boolean flag=false; //  element not found
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                flag=true; // element found
                break;
            }
        }
        if(flag==false) System.out.println("element not found");
        else System.out.println("element found ");
    }
}
