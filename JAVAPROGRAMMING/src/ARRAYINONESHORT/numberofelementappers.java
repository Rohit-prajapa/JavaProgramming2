package ARRAYINONESHORT;
import java.util.Scanner;
public class numberofelementappers {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int[] arr={10,23,5,67,5,37,78,6,54,5,4,3,28,5,8,5,9,40,5};
        int count=0;
        int x=5;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                count++;
            }

        }
        System.out.println(count);
    }
}
