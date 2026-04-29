package ARRAY2D;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;
public class outputinarray2D {
    static void main() {
        ArrayList<Integer> a= new ArrayList<>();
        a.add(3);
        a.add(2);
        a.add(9);
        a.add(1);

        ArrayList<Integer> b= new ArrayList<>();
        b.add(31);
        b.add(12);
        b.add(7);

        ArrayList<Integer> c= new ArrayList<>();
        c.add(62);
        c.add(35);
        c.add(6);
        c.add(91);
        c.add(98);
        c.add(90);

        ArrayList<ArrayList<Integer>> arr  =new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);

//        for(int i=0; i<arr.size(); i++){
//            for(int j=0; j<arr.get(i).size(); j++){
//                System.out.print(arr.get(i).get(j)+" ");
//            }
//            System.out.println();
//        }
        arr.add(new ArrayList<>());
        arr.get(arr.size()-1).add(10); arr.get(arr.size()-1).add(20);
        for(ArrayList<Integer> list: arr){
            for(int ele: list){
                System.out.print(ele+" ");
            }
            System.out.println();
        }

    }
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> ans= new ArrayList<>();
        for(int i=0; i<n; i++){
            ans.add(new ArrayList<>());
            for(int j=0; j<=i; j++){
                if(j==0 || j==i) ans.get(i).add(1);
                else {
                    int val=ans.get(i-1).get(j)+ans.get(i-1).get(j-1);
                    ans.get(i).add(val);
                }
            }

        }
        return ans;
    }

}
