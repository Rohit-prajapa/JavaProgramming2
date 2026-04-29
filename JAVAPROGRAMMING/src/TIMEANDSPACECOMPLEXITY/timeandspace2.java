package TIMEANDSPACECOMPLEXITY;
import java.util.Scanner;
public class timeandspace2 {
    static void main() {
        int[] arr={5,1,3,4,2,4,};
        int n=arr.length;
        boolean[] flag= new boolean[n+1];
        for(int i=0; i<n; i++){
            int ele=arr[i];
            if(flag[ele]==true){
                System.out.println("found: ");
            }
            else{
                flag[ele]=true;
            }
        }
    }
}
