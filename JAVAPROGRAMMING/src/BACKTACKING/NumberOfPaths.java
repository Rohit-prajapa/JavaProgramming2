package BACKTACKING;

import java.nio.file.Paths;

public class NumberOfPaths {
//    public int numberOfPaths(int m, int n) {
//        return Paths(0,0,m-1,n-1);
//    }
static void main() {
    int m=3, n=3;
    boolean[][] visited=new boolean[m][n];
    System.out.println(Paths(0,0,m-1,n-1,visited,""));
}
    private static  int Paths(int r, int c, int er, int ec,  boolean[][] visited,String s) {
        if(r==er && c==ec) {
            System.out.println(s);
            visited[r][c]=false;// backtracking
            return 1;
        }
        if(r>er || c>ec || r<0 || c<0 || visited[r][c]) return 0;
        visited[r][c]=true;
        int left=Paths(r,c-1,er,ec,visited,s+'l');
        int up=Paths(r-1,c,er,ec,visited,s+'u');
        int rightway=Paths(r,c+1,er,ec,visited,s+'R');
        int downway=Paths(r+1,c,er,ec,visited,s+'D');
        visited[r][c]=false;// backtracking
        return rightway+downway+left+up;
    }
}
