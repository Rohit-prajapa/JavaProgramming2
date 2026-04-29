package DYNAMNICPROGRAMMING;

import java.lang.reflect.Array;
import java.util.Arrays;

public class StrickerThief {
    static int[] dp;
    public int findMaxSum(int arr[]) {
        dp=new int[arr.length];
        Arrays.fill(arr,-1);
        return loot(0,arr);
    }
    private int loot(int i, int[] arr) {
        if(i>=arr.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int pick=arr[i]+loot(i+2,arr);
        int skip=loot(i+1,arr);
        int ans=Math.max(pick,skip);
        return ans;
    }
}
