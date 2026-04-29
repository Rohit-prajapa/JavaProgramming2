package BINARYTREE;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

import static RECURSION.Elementexistornot.exits;
import static RECURSION.sumofn.sum;
import static java.nio.file.Files.size;

class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}
class quad{
    int max;
    int min;
    int size;
    int sum;
    quad(int max, int min,int size, int sum){
        this.max=max;
        this.min=min;
        this.size=size;
        this.sum=sum;
    }
    void display(){
        System.out.println(max+" "+min+" "+" "+size+" "+sum);
    }
}
class pair{
    Node node;
    int level;
    pair( Node node, int level){
        this.node=node;
        this.level=level;
    }
}
public class Implementation {
    public static quad maxminsizesum(Node root){
        if(root==null) return new quad(Integer.MIN_VALUE, Integer.MAX_VALUE,0,0);
        quad lst=maxminsizesum(root.left);
        quad rst=maxminsizesum(root.right);
        int max=Math.max(root.val,Math.max(lst.max,rst.max));
        int min=Math.min(root.val,Math.min(lst.min,rst.min));
        int size=1+lst.size+rst.size;
        int sum=root.val+lst.sum+rst.sum;
        return new quad(max, min,size,sum);
    }
    private Node root;
    private int p;
    private int q;

    static void main() {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
 
//        levelorder(a);
//        levelorderlinewise(a);
//        display(a);
//        System.out.println();
//
//        preorder(a);
//        System.out.println();
//
//        inorder(a);
//        System.out.println();
//
//        postorder(a);
//        System.out.println();
//        System.out.println(size(a));
//        System.out.println();
//        System.out.println(sum(a));
//        System.out.println();
//        System.out.println(product(a));
//        System.out.println();
//        System.out.println(level(a));
//        System.out.println(maxminsizesum(a).max);
        maxminsizesum(a).display();
    }

    private static void levelorderlinewise(Node root) {
        Queue<pair> q= new LinkedList<>();
         int currlevel=0;
         q.add(new pair(root,0));

        while(q.size()>0){
            pair front=q.remove();
            if(front.level!=currlevel) {
                currlevel++;
                System.out.println();
            }
            System.out.print(front.node.val+" ");
            if(front.node.left!=null) q.add(new pair(front.node.left,front.level+1));
            if(front.node.right!=null) q.add(new pair(front.node.right,front.level+1));
        }
    }
    private static void levelorder(Node root) {
        Queue<Node> q= new LinkedList<>();
        q.add(root);
        while(q.size()>0){
            Node front=q.remove();
            System.out.print(front.val+" ");
            if(front.left!=null) q.add(front.left);
           if(front.right!=null) q.add(front.right);
        }
    }

    private static int product(Node root) {
        if(root==null) return 1;
        return root.val*(product(root.left)*product(root.right));
    }

    private static int sum(Node root) {
        if(root==null) return 0;
        return root.val+sum(root.left)+sum(root.right);
    }

    private static int  size(Node root) {
        if(root==null) return 0;
        return 1+size(root.left)+size(root.right);
    }
    private static int   level(Node root) {
        if(root==null) return 0;
        int leftsubtree=level(root.left);
        int rightsubtree=level(root.right);
        return 1+Math.max(leftsubtree,rightsubtree);
    }

    private static void display(Node root) {
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
    private static void preorder(Node root) {
        if(root==null) return;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }
    private static void inorder(Node root) {
        if(root==null) return;
        inorder(root.left);
        System.out.print(root.val+" ");

        inorder(root.right);
    }
    private static void postorder(Node root) {
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }

}
