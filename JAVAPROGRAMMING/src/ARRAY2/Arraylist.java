package ARRAY2;
import java.util.ArrayList;
import java.util.Collections;

public class Arraylist {
    static void main() {
        ArrayList<Integer> arr= new ArrayList<> ();
        arr.add(56);
        arr.add(64);
        arr.add(43);
        arr.add(18);
        arr.add(54);
// method -1 to print element
        System.out.println(arr.get(0));
        System.out.println(arr.get(1));
        System.out.println(arr.get(2));
        System.out.println(arr.get(4));
        arr.set(3,79);
        System.out.println(arr.get(3));

        System.out.println(arr);

        // 2nd method print element
        for(int i=0; i<arr.size(); i++){
            System.out.print(arr.get(i)+" ");
        }
        // method-3 to print element
        System.out.println();
       for(int ele: arr){
           System.out.print(ele+" ");
       }
       arr.add(91);
        System.out.println(arr);

        arr.add(2,101);
        System.out.println(arr);

        //reverse the array

        Collections.reverse(arr);
        System.out.println(arr);

        int i=0, j=arr.size()-1;
        while(i<j){
            int temp=arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }
        System.out.println(arr);

    }
}
