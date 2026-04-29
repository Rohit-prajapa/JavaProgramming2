package LINKLISTINONE;
class Listnode{
    int val;
    Listnode next;
    Listnode prev;
    Listnode(int val){
        this.val=val;
    }
}
class Dll{
Listnode head;
Listnode tail;
int size;

void insetathead(int val){
    Listnode temp=new Listnode(val);
    if(head==null) head=tail=temp;
    else{
        temp.next=head;
        head.prev=temp;
        head=temp;
    }
    size++;
}
void insetattail(int val){
        Listnode temp=new Listnode(val);
        if(head==null) head=tail=temp;
        else{
            tail.next=temp;
            temp.prev=tail;
            tail=temp;
        }
        size++;
    }
    void display(){
    Listnode temp=head;
    while(temp!=null){
        System.out.print(temp.val+" ");
        temp=temp.next;
    }
        System.out.println();
    }
    void displayreverse(){
        Listnode temp=tail;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.prev;
        }
        System.out.println();
    }
    void deleteathead(){
    if(size==0){
        System.out.print("list is empty: ");
        return;
    }
    else{
        if(size==1) head=tail=null;
        head=head.next;
        head.prev=null;
    }
    size--;
    }
    void deleteattail(){
        if(size==0){
            System.out.print("list is empty: ");
            return;
        }
        else{
            if(size==1) head=tail=null;
            tail=tail.prev;
            tail.next=null;
        }
        size--;
    }
    void insert(int idx, int val){
    if(idx<0 || idx>size){
        System.out.print("invalid index: ");
        return;
    }
    if(idx==0){
        insetathead(val);
        return;
    }
    if(idx==size){
        insetattail(val);
        return;
    }

    Listnode a=new Listnode(val);
    Listnode temp=head;
    for(int i=1; i<=idx-1; i++){
        temp=temp.next;
    }
    a.next=temp.next;
    a.prev=temp;
    temp.next=a;
    a.next.prev=a;
    size++;

    }
}
public class DoubleLinkedListClass {
    static void main() {
    Dll list=new Dll();
    list.insetathead(10);
    list.insetathead(20);
    list.insetathead(30);
    list.display();
        list.insetattail(40);
        list.display();
        list.displayreverse();
        list.deleteathead();
        list.display();
        list.deleteattail();
        list.display();
    }
}
