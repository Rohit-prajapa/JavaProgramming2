package STACKSINONESHORT;
import java.util.Stack;
import org.w3c.dom.Node;

class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val=val;
    }
}
public class removednodefromlinkedlist {
    public ListNode removeNodes(ListNode head) {
        Stack<ListNode> st = new Stack<>();
        ListNode temp = head;
        while (temp != null) {
            while (st.size() > 0 && st.peek().val < temp.val) {
                st.pop();
                st.push(temp);
            }
            while(st.size()>0){
                ListNode top=st.pop();
                top.next=temp;
                temp=top;
        }
    }
        return temp;
    }
}
