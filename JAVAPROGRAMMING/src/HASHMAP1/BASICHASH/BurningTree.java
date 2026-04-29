package HASHMAP1.BASICHASH;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class BurningTree {
    static Node start;
    static HashMap<Node, Node> parents;
    public int minTime(Node root, int target) {
        start=null;
        parents=new HashMap<>();
        dfs(root,target);
        Queue<pair> q=new LinkedList<>();
        q.add(new pair(start,0));
        HashSet<Node> burned=new HashSet<>();
        burned.add(start);
        int time=0;
        while(q.size()>0){
            pair front=q.remove();
            int dist=front.dist;
            time=Math.max(time,dist);
            Node node=front.node;

            if(root.left!=null && !burned.contains(root.left)) {
                q.add(new pair(root.left, dist + 1));
                burned.add(root.left);
            }
            if(root.right!=null && !burned.contains(root.right)) {
                q.add(new pair(root.right, dist + 1));
                burned.add(root.right);
            }
            if(parents.containsKey(node) && !burned.contains(parents.get(node))) {
                q.add(new pair(parents.get(node), dist + 1));
                burned.add(parents.get(node));
            }
        }
        return time;
    }

    private void dfs(Node root, int target) {
        if(root==null) return;
        if(root.data==target) start=root;
        if(root.left!=null) parents.put(root.left,root);
        if(root.right!=null) parents.put(root.right,root);
        dfs(root.left,target);
        dfs(root.right,target);
    }
}
