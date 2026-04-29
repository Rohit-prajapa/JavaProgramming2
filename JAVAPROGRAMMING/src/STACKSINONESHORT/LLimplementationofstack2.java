package STACKSINONESHORT;
class  node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class stack{
    node head;
    int len;

    int peek(){
        if(len==0){
            System.out.println("stack is empty:");
            return -1;
        }
        return head.val;
    }
    int pop(){
        if(len==0){
            System.out.println("stack is empty:");
            return -1;
        }
        int x=head.val;
        head=head.next;
        len--;
        return x;
    }
    void push(int ele){
        node temp=new node(ele);
        if(len==0) head=temp;
       else{
            temp.next=head;
            head=temp;
        }
       len++;
    }
    int size(){
        return len;
    }
    void display(){
        node temp=head;
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class LLimplementationofstack2 {
    static void main() {
        Stack st=new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.display();

        st.pop();
        st.display();

        System.out.println(st.peek());
    }
}
