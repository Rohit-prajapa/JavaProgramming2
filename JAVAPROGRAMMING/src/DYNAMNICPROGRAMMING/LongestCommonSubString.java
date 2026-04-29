package DYNAMNICPROGRAMMING;

public class LongestCommonSubString {
    public int longCommSubstr(String s1, String s2) {
        int m=s1.length();
        int n=s2.length();
        int[][] dp=new int[m+1][n+1];
        int maxlen=0;
        for(int i=1; i<=m; i++){
            for(int j=1; j<=n; j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)) dp[i][j]=1+dp[i-1][j-1];
                else  dp[i][j]=0;
                maxlen=Math.max(maxlen,dp[i][j]);
            }
        }
        return maxlen;
        }
    }
//    static int maxlen;
//    public int longCommSubstr(String s1, String s2) {
//        int m=s1.length();
//        int n=s2.length();
//        maxlen=0;
//        LCS(m-1,n-1,new StringBuilder(s1), new StringBuilder(s2));
//        return maxlen;
//    }
//
//    static int  LCS(int i, int j, StringBuilder s1, StringBuilder s2) {
//        if(i<0 || j<0) return 0;
//        if(s1.charAt(i)==s2.charAt(j)) {
//            int len = 1 + LCS(i - 1, j - 1, s1, s2);
//            maxlen = Math.max(maxlen, len);
//            return len;
//        }
//        else{
//            int len=Math.max(LCS(i-1,j,s1,s2),LCS(i,j-1,s1,s2));
//            maxlen=Math.max(maxlen,len);
//            return 0;
//        }
//    }

