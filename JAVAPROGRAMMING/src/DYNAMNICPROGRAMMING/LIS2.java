package DYNAMNICPROGRAMMING;

import java.util.ArrayList;

public class LIS2 {
    static int lis(int arr[]) {
        int n=arr.length;
        ArrayList<Integer> ans= new ArrayList<>();
        for(int ele: arr) {
            if (ans.size() == 0 || ele> ans.get(ans.size() - 1)) ans.add(ele);
            else replace(ele,ans);
        }
        return ans.size();
    }

    private static void replace(int ele, ArrayList<Integer> ans) {
        int lo=0, hi=ans.size()-1 ,lb=-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(ans.get(mid)>=ele){
                lb=mid;
                hi=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        ans.set(lb,ele);
    }
}
