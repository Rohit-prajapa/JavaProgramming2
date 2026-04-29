package QUEUESINSHORT;

import java.util.LinkedList;
import java.util.Queue;

public class basic {
    static void main() {
        Queue<Integer> q= new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(50);
        System.out.println(q+" "+q.size());
        System.out.println(q.peek());
        q.remove();
        System.out.println(q+" "+q.size());
        System.out.println(q.peek());

    }
}
