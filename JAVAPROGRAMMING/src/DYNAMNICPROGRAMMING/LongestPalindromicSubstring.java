package DYNAMNICPROGRAMMING;

public class LongestPalindromicSubstring {
    public String getLongestPal(String s) {
        int n=s.length();
        int[][] dp=new int[n][n];
        int maxlen=1;
        for(int i=0; i<n; i++){
            int row=0;
            for(int col=i; col<n; col++,row++){
                if(row==col) dp[row][col]=1;
               if(s.charAt(row)==s.charAt(col)) {
                   if(dp[row+1][col-1]!=0) dp[row][col]=dp[row+1][col-1]+2;
               }
                maxlen=Math.max(maxlen,dp[row][col]);
            }
        }
        String ans="";
        for(int i=0; i<n; i++){
            int row=0;
            for(int col=i; col<n; col++,row++){
               if(dp[row][col]==maxlen){
                   ans=s.substring(row,col+1);
                   return ans;
               }
            }
        }
        return ans;
    }
}


// public String longCommSubstr(String s1, String s2) {
//        int m=s1.length();
//        int n=s2.length();
//        int[][] dp=new int[m+1][n+1];
//        int maxlen=0;
//        for(int i=1; i<=m; i++){
//            for(int j=1; j<=n; j++){
//                if(s1.charAt(i-1)==s2.charAt(j-1)) dp[i][j]=1+dp[i-1][j-1];
//                else  dp[i][j]=0;
//                maxlen=Math.max(maxlen,dp[i][j]);
//            }
//        }
//        int x=0;
//        int y=0;
//        for(int i=1; i<=m; i++){
//             boolean flag=false;
//            for(int j=1; j<=n; j++){
//                if(dp[i][j]==maxlen){
//                    x=i;
//                    y=j;
//                    flag=true;
//                    break;
//                }
//            }
//            if(flag) break;
//        }
//        StringBuilder ans=new StringBuilder("");
//        while(x>=1 && y>=1){
//            if(s1.charAt(x-1)==s2.charAt(y-1)){
//                ans.append(s1.charAt(x-1));
//                x--;
//                y--;
//            }
//            else break;
//        }
//        ans.reverse();
//        return ans.toString();
//    }