package STACKSINONESHORT;

import java.util.Stack;

public class pushatbottom2 {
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
        Stack<Integer> st=new Stack<>();
        st.push(10);// bottom
        st.push(20);
        st.push(30);
        st.push(40); // top

        int ele=50;
        System.out.println(st);
        pushatbottom(st,ele);
        System.out.println(st);
    }
}
