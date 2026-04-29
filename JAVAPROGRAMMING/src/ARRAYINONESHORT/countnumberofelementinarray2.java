package ARRAYINONESHORT;
import java.util.Scanner;
public class countnumberofelementinarray2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int[] arr={12,3,4,5,68,59,40,37,67,56,67,5,5,8,89,34,56};
        int count=0;
        int x=5;
        for(int i=0; i<arr.length; i++){
           if(arr[i]>x) {
               count++;
           }
        }
        System.out.println(count);
    }
}
