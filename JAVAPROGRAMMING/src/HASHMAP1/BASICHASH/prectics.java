package HASHMAP1.BASICHASH;

import java.util.HashSet;

public class prectics {
    static void main() {
        HashSet<Integer> set=new HashSet<>();
        set.add(10);
        set.add(90);
        set.add(67);
        set.add(89);
        set.add(99);

        for(int ele:set){
            ele*=2;
            System.out.print(ele+" ");
        }
        System.out.println();
        for(int ele:set){
            System.out.print(ele+" ");
        }
    }
}
