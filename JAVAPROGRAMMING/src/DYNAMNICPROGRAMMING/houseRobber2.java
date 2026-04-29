package DYNAMNICPROGRAMMING;

public class houseRobber2 {
    public int rob(int[] arr) {
        int n=arr.length;
        if(n==1) return arr[0];
        int case1=robDp(arr,0,n-2);
        int case2=robDp(arr,1,n-1);
        return Math.max(case1,case2);
    }

    private int robDp(int[] arr, int start, int end) {
        int[] dp=new int[end-start+1];
        dp[0]=arr[start];
        if(dp.length>1){
            dp[1]=Math.max(arr[start],arr[start+1]);
        }
        for(int i=2; i<arr.length; i++) {
            dp[i] = Math.max(dp[i - 1], arr[start + 1] + dp[i - 2]);
        }
        return dp[dp.length-1];
    }
}
