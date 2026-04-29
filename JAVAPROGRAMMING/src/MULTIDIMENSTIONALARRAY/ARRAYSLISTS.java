package MULTIDIMENSTIONALARRAY;
import java.util.ArrayList;
import java.util.Scanner;
public class ARRAYSLISTS {
    static void main() {
        ArrayList<Integer> a=new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);

        ArrayList<Integer> b=new ArrayList<>();
        b.add(98);
        b.add(37);


        ArrayList<Integer> c=new ArrayList<>();
        c.add(34);
        c.add(76);
        c.add(45);
        c.add(90);

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ans.add(a);
        ans.add(b);
        ans.add(c);

//        System.out.println(ans);
//        System.out.println(ans.get(1).get(1));
//        System.out.println(ans.get(1).add(56));
//        System.out.println(ans);
//        System.out.println(ans.get(2).get(2));
//        System.out.println(ans.get(0).set(1,69));
//

        for(int i=0; i<ans.size(); i++){
            for(int j=0; j<ans.get(i).size(); j++){
                System.out.print(ans.get(i).get(j)+" ");
            }
            System.out.println( );
        }

    }
}
