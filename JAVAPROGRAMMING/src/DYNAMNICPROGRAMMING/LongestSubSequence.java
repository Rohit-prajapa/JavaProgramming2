package DYNAMNICPROGRAMMING;

public class LongestSubSequence {
    static void main() {
        String s1="anuj";
        String s2="anjum";
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i<=m; i++) {
            for (int j = 1; j<=n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) dp[i][j] = 1 + dp[i - 1][j - 1];
                else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        // now printing the string
        StringBuilder ans=new StringBuilder("");
        int i=m, j=n;
        while(i>0 && j>0){
            if(s1.charAt(i-1)==s2.charAt(j-1)){
                ans.append(s1.charAt(i-1));
                i--;
                j--;
            }
            else{
                if(dp[i-1][j]>=dp[i][j-1]) i--;
                else j--;
            }
        }
        System.out.println(ans+" ");
        ans.reverse();
        System.out.println(ans+" ");
    }
    static int lcs(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i<=m; i++) {
            for (int j = 1; j<=n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) dp[i][j] = 1 + dp[i - 1][j - 1];
                else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        return dp[m][n];
    }
}


// static int lcs(String s1, String s2) {
//        int m=s1.length();
//        int n=s2.length();
//        int [][] dp=new int[m][n];
//        for(int i=0; i<m; i++){
//            for(int j=0; j<n; j++){
//                dp[i][j]=-1;
//            }
//        }
//        return helper(m-1,n-1,new StringBuilder(s1),new StringBuilder(s2),dp);
//    }
//
//    static int helper(int i, int j, StringBuilder s1, StringBuilder s2,int [][] dp) {
//        if(i<0 || j<0) return 0;
//        if(dp[i][j]!=-1)  return dp[i][j];
//        if(s1.charAt(i)==s2.charAt(j)) return dp[i][j]=1+helper(i-1,j-1,s1,s2,dp);
//        else return dp[i][j]=Math.max(helper(i-1,j,s1,s2,dp),helper(i,j-1,s1,s2,dp));
//
//    }