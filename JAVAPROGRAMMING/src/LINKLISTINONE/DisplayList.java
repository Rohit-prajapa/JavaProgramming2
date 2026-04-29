package LINKLISTINONE;
import java.util.Scanner;

import static java.lang.reflect.Array.get;
class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
public class DisplayList {
    public static int get(node head, int idx) {
        node temp=head;
        for (int i = 1; i <= idx; i++) {
            temp = temp.next;
        }
        return temp.val;

    }
    public static void displayrec(node head){
        if(head==null) return;
        displayrec(head.next);
        System.out.print(head.val+" ");
//        displayrec(head.next);
    }
    public static void display(node head) {
        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
        static void main () {
        Scanner sc=new Scanner(System.in);
            node a = new node(sc.nextInt());
            node b = new node(sc.nextInt());
            node c = new node(sc.nextInt());
            node d = new node(sc.nextInt());
            node e = new node(sc.nextInt());
            node f = new node(sc.nextInt());


            a.next = b;
            b.next = c;
            c.next = d;
            d.next = e;
            e.next = f;
//            display(a);
//            displayrec(a);
            System.out.println(get(a,2));

        }
    }

