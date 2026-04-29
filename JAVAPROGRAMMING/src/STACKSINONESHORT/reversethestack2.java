package STACKSINONESHORT;

import java.util.Stack;

public class reversethestack2 {
    public static void reversestack(Stack<Integer> st){
        if(st.size()<=1){
            return;
        }
        int top=st.pop();
        reversestack(st);
        pushatbottom(st,top);

    }
    public static void pushatbottom(Stack<Integer> st, int ele){
        if(st.size()==0){
            st.push(ele);
            return;
        }
        int top=st.pop();
        pushatbottom(st,ele);
        st.push(top);
    }
    static void main() {
        Stack<Integer> st= new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);
        int ele=60;
        pushatbottom(st,ele);
        System.out.println(st);
        reversestack(st);
        System.out.println(st);
    }
}
