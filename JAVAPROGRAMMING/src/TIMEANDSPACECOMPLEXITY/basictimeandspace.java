package TIMEANDSPACECOMPLEXITY;
import java.util.Scanner;
public class basictimeandspace {
    static void main() {
        int[] arr={5,1,3,4,2,4};
        for(int i=0; i<arr.length; i++){
            boolean flag=false;
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]==arr[j]){
                    System.out.print("duplicate found: "+arr[i]);
                    flag=true;
                    break;
                }
            }
            if(!flag) {
                System.out.println("not found");
            }
            }
        }
    }

