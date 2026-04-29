package HASHMAP1.BASICHASH;

import java.util.HashMap;
import java.util.HashSet;

public class Sets_STL {
    static void main() {
        HashSet<Integer> set= new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(40);
        set.add(90);
        set.add(100);
        set.add(56);
        set.add(99);

        System.out.println(set.size());
        System.out.println(set.contains(40));
        System.out.println(set.contains(94));
        set.remove(40);
        System.out.println(set.contains(40));
        System.out.println(set.size());
    }
}
