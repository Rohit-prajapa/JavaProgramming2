package ARRAYINONESHORT;
import java.util.Scanner;
public class findgreatethanx {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int[] arr={10,3,30,40,56,76,35,56,78,98,90,10,20};
        int count=0;
        int x=10;
        for(int i=0;i<arr.length; i++){
         if(arr[i]>x){
             count++;
         }
        }
        System.out.println("number of element greater than x is "+count);
    }
}
