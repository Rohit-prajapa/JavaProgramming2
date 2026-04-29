package BACKTACKING;
import java.util.*;
public class RatInMaze {
    public ArrayList<String> ratInMaze(int[][] maze) {
        ArrayList<String> ans= new ArrayList<>();
        int n=maze.length;
        if (maze[0][0] == 0) return ans;
        boolean[][] visited=new boolean[n][n];
        Paths(0,0,n-1,n-1,visited,"",maze,ans);
        Collections.sort(ans);
        return ans;
    }
    private static  void Paths(int r, int c, int er, int ec,  boolean[][] visited,String s,int[][] maze, ArrayList<String> ans) {
        if(r==er && c==ec) {
           ans.add(s);
            visited[r][c]=false;// backtracking
            return;
        }
        if(r>er || c>ec || r<0 || c<0 || maze[r][c]==0 || visited[r][c]) return;
        visited[r][c]=true;
        Paths(r,c-1,er,ec,visited,s+'L',maze,ans);
        Paths(r-1,c,er,ec,visited,s+'U',maze,ans);
        Paths(r,c+1,er,ec,visited,s+'R',maze,ans);
        Paths(r+1,c,er,ec,visited,s+'D',maze,ans);
        visited[r][c]=false;// backtracking
        return;
    }
}
