package HEAPSINJAVA;

import java.util.PriorityQueue;

public class PriorityQueueSTL {
    static void main() {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(10);
        pq.add(20);
        pq.add(-40);
        System.out.println(pq.peek());
        pq.add(-87);
        System.out.println(pq.peek());
        System.out.println(pq.size());
        System.out.println(pq.remove());
        System.out.println(pq.peek());
        System.out.println(pq);
        for(int ele: pq){
            System.out.print(ele+" ");
        }
        pq.add(2);
        pq.add(8);
        pq.add(6);
        pq.add(10);
        pq.add(17);
        pq.add(7);
        pq.add(19);
        for(int ele:pq){
            System.out.print(ele+" ");
        }

    }
}
