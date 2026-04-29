package LINKLISTINONE;

class Linkedlist{
    node head;// null
    node tail;//
    int size;// null
    void addAttail(int val){
        node temp=new node(val);
        if(tail==null) head=tail=temp;
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    void addAtHead(int val){
        if(head==null){
            addAtHead(val);
            return;
        }
            node temp=new node(val);
            temp.next=head;
            head=temp;
            size++;
    }
    void deleteAtHead(int val){
        head=head.next;
        if(head==null) tail=null;
        size--;
    }
    boolean search(int val){
        if(head==null) return false;
        node temp=head;
        while(temp!=null){
            if(temp.val==val) return true;
            temp=temp.next;
        }
        return false;
    }
    void display(){
        if(head==null) return;
        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    void insert(int idx, int val) {
        if (idx < 0 || idx > size) {
            System.out.println("invalid index: ");
            return;
        }
        if (idx == 0) addAtHead(val);
        else if (idx == size) addAttail(val);
        else {
            node temp = head;
            for (int i = 1; i <= idx - 1; i++) {
                temp = temp.next;
            }
            node t = new node(val);
            t.next = temp.next;
            temp.next = t;
            size++;
        }
    }
    int get(int idx) {
        node temp=head;
        for (int i = 1; i <= idx; i++) {
            temp = temp.next;
        }
        return temp.val;
    }
    void delete(int idx) {
        if(idx<0 || idx>=size){
            System.out.println("invalid index:");
            return;
        }
        node temp=head;
        for(int i=1; i<=idx-1; i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        if(idx==size-1) tail=temp;
        size--;
    }
}
public class LinkedListDataStructure {

    static void main() {
        Linkedlist l=new Linkedlist();
        l.addAttail(10);
        l.addAttail(20);
        l.addAttail(30);
        l.addAttail(40);
        l.addAttail(50);
        l.display();

        l.addAtHead(80);
        l.display();

        l.deleteAtHead(80);
        l.display();
//        System.out.println(l.size);
//        System.out.println(l.search(20));
        l.insert(1,60);
        l.display();
        System.out.println(l.get(3));
        l.delete(2);
        l.display();
    }
}
