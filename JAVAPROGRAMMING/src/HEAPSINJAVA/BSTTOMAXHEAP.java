package HEAPSINJAVA;

import java.util.ArrayList;

public class BSTTOMAXHEAP {
    static int idx;
    public static void convertToMaxHeapUtil(Node root) {
        idx=0;
        ArrayList<Integer> list= new ArrayList<>();
        inorder(root,list);
        postorder(root,list);
    }

    private static void postorder(Node root, ArrayList<Integer> list) {
        if(root==null) return;
        postorder(root.left,list);
        postorder(root.right,list);
        root.data=list.get(idx++);

    }

    private static void inorder(Node root, ArrayList<Integer> list ) {
        if(root==null) return;
        inorder(root.left,list);
        list.add(root.data);
        inorder(root.right,list);
    }
}
