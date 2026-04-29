package HASHMAP1.BASICHASH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node right;
    Node left;
}
class pair{
    int dist;
    Node node;
    pair(Node node, int dist){
        this.node=node;
        this.dist=dist;
    }
}
public class TOpView {
    public ArrayList<Integer> topView(Node root) {
        ArrayList<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        Queue<pair> q=new LinkedList<>();
        q.add(new pair(root,0));
        int minDist=Integer.MAX_VALUE;
        int maxDist=Integer.MIN_VALUE;
        while(q.size()>0){
            pair front=q.remove();
            Node node =front.node;
            int dist=front.dist;
            minDist=Math.min(dist,minDist);
            maxDist=Math.max(dist,maxDist);
            if(!map.containsKey(dist)) map.put(dist, node.data);
            if(node.left!=null) q.add(new pair(node.left,dist-1));
            if(root.right!=null) q.add(new pair(node.right, dist+1));
        }
        for(int i=minDist; i<=maxDist; i++){
            ans.add(map.get(i));
        }
        return ans;
    }
}
