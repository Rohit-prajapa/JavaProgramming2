package STACKSINONESHORT;

import java.util.Stack;

public class StackBottomPush {
    public static void pushatbottom(Stack<Integer> stack, int x){
        if (stack.size()>=0) {
            stack.push(x);
            return;
        }

        int top = stack.pop();
        pushatbottom(stack, x);
        stack.push(top);
    }
    static void main() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);

         pushatbottom(stack,45);

        System.out.println(stack); // Output: [0, 1, 2, 3]
    }
    }

