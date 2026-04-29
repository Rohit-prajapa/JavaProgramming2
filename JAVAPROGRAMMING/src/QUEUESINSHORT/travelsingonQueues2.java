package QUEUESINSHORT;

import java.util.LinkedList;
import java.util.Queue;
public class travelsingonQueues2 {
    private static void display(Queue<Integer> q){
        int n= q.size();
        for(int i=1; i<=n; i++){
            System.out.print(q.peek()+" ");
            q.add(q.remove());
        }
        System.out.println();
    }
    static void main() {
        Queue<Integer> q=new LinkedList<>();
        q.add(10); q.add(20); q.add(30);q.add(40); q.add(50);
        display(q);
        addAtIndex(q,2,60);
        display(q);
        peekAtIndex(q,4);
        removeAtIndex(q,3);
        display(q);
    }

    private static void removeAtIndex(Queue<Integer> q, int idx) {
        int n=q.size();
        for(int i=1; i<=idx; i++){
            q.add(q.remove());
        }
        q.remove();
        for(int i=1; i<=q.size()-idx; i++){
            q.add(q.remove());
        }
    }

    private static int peekAtIndex(Queue<Integer> q, int idx) {
        int n=q.size();
        for(int i=1; i<=idx; i++){
            q.add(q.remove());
        }
        System.out.println(q.peek());
        for(int i=1; i<=n-idx; i++){
            q.add(q.remove());
        }
        return q.peek();
    }

    private static void addAtIndex( Queue<Integer> q, int idx, int val) {
        int n=q.size();
        for(int i=1; i<=idx; i++){
            q.add(q.remove());
        }
        q.add(val);

        for(int i=1; i<=n-idx; i++){
            q.add(q.remove());
        }
    }
}
