package HEAPSINJAVA;
import java.util.*;
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}
public class IsBinarytree {
    static int s;
    public boolean isHeap(Node root) {
        s=size(root);
        return ismaxheap(root) && isCBT(root,1);
    }

    private int size(Node root) {
        if(root==null) return 0;
        return 1+size(root.left)+size(root.right);

    }

    private boolean isCBT(Node root, int idx) {
        if(root==null) return true;
        if(idx>s) return false;
       return isCBT(root.left,2*idx) && isCBT(root.right,2*idx+1);
    }

    private boolean ismaxheap(Node root) {
        if(root==null) return true;
        int leftval=(root.left!=null) ? root.left.data : Integer.MIN_VALUE;
        int rightval=(root.right!=null) ? root.right.data : Integer.MIN_VALUE;
        if(root.data <=leftval || root.data<=rightval) return false;
            return ismaxheap(root.left) && ismaxheap(root.right);

    }
}
