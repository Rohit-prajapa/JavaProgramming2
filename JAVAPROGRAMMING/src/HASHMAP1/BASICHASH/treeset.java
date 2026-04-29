package HASHMAP1.BASICHASH;
import java.util.TreeSet;
public class treeset {
    static void main() {
        TreeSet<Integer> set=new TreeSet<>();
        set.add(90);
        set.add(80);
        set.add(76);
        set.add(78);
        set.add(54);
        set.add(40);
        set.add(90);

        System.out.println(set.size());
        System.out.println(set);

        set.remove(90);
        System.out.println(set.size());

        System.out.println(set.contains(89));
        System.out.println(set);
    }
}
