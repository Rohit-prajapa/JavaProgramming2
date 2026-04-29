package STACKSINONESHORT;
import java.util.Scanner;
import java.util.Stack;

public class basic {
    static void main() {
        Scanner sc=new Scanner(System.in);
        Stack<String> st=new Stack<>();
        st.push("rohit");
        st.push("satyam");
        st.push("vishal");
        st.push("abhishek");
        st.push("rahul");
        st.push("ankish");
        System.out.println(st.size());
        System.out.println(st);  // t.c=O(n)
        st.pop();
        System.out.println(st+" "+st.size());
        System.out.println(st.peek());

    }
}
