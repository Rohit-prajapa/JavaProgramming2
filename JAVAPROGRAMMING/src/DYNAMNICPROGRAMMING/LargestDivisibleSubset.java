package DYNAMNICPROGRAMMING;

import java.util.ArrayList;
import java.util.Arrays;

public class LargestDivisibleSubset {
    public ArrayList<Integer> largestSubset(int[] arr) {
        int n=arr.length;
        Arrays.sort(arr);
        int[] dp=new int[n];
        Arrays.fill(arr,1);
        int maxlen=1;
        for(int i=n-2; i>=0; i--){
            int max=0;
            for(int j=i+1; j<n; j++){
                if(arr[j]%arr[i]==0){
                    max=Math.max(max,dp[j]);
                }
            }
            dp[i]+=max;
            maxlen=Math.max(maxlen,dp[i]);
        }
        int idx=0;
        for(int i=0; i<n; i++){
            if(dp[i]==maxlen){
                idx=i;
                break;
            }
        }
        ArrayList<Integer> ans=new ArrayList<>();
        ans.add(arr[idx]);
        maxlen--;
        return ans;
    }
}
