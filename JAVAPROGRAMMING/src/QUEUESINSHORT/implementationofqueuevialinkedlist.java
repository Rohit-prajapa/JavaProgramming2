package QUEUESINSHORT;
class Myqueue{
    class Node {
        int val;
        Node next;
        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }
    Node front, rare;
    Myqueue(){
        front=rare=null;
    }
    void add(int x){
        Node newNode= new Node(x);

        if(rare==null){
            front=rare=newNode;
            return;
        }
        rare.next=newNode;
        rare=newNode;
    }
    int remove(){
        if(front==null){
            System.out.println("queue is empty: ");
            return -1;
        }
        front=front.next;

        return front.val;
    }
    int peek(){
        if(front==null){
            System.out.println("queue is empty: ");
            return -1;
        }
        return front.val;
    }
}
public class implementationofqueuevialinkedlist {
    static void main() {
        Myqueue q= new Myqueue();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.peek());
    }
}
