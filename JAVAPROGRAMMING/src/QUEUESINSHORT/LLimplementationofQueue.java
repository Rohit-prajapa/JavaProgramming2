package QUEUESINSHORT;
class lyqueue{
    class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    Node head;
    Node tail;
    int size;

    void add(int val){
        Node temp=new Node(val);
        if(tail==null) head=tail=temp;
       else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    int remove(){
        if(head==null){
            System.out.println("queue is empty: ");
            return -1;
        }
        int front= head.val;
        head=head.next;
        size--;
        return front;
    }
    int peek(){
        if(head==null){
            System.out.println("queue is empty: ");
            return -1;
        }
        return head.val;
    }
}
public class LLimplementationofQueue {
    static void main() {
        lyqueue q= new lyqueue();
        q.add(10); q.add(20); q.add(30);
        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.peek());
    }
}
