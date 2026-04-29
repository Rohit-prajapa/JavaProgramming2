package ARRAY2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class addingone2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int[] arr= new int[n];
        System.out.println("enter "+n+" element");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer> ans= new ArrayList<>();

        int carry=1;
        for(int i=arr.length-1; i>=0; i--){
            int sum=arr[i]+carry;
            ans.add(sum%10);
            carry=sum/10;
        }
        if(carry==1) ans.add(1);
        Collections.reverse(ans);

        for(int ele: ans){
            System.out.print(ele+" ");
        }

    }
}
