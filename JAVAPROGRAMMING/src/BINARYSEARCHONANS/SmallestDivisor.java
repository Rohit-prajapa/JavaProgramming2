package BINARYSEARCHONANS;

public class SmallestDivisor {
    int smallestDivisor(int[] arr, int k) {
        int max=Integer.MIN_VALUE;
        for(int ele:arr){
            max=Math.max(max,ele);
        }
        int lo=1, hi=max, divisior=-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(divisior(mid,arr)<=k) {
                hi = mid - 1;
                divisior=mid;
            }
            else lo=mid+1;
        }
        return divisior;
    }

    private int divisior(int divisior, int[] arr) {
        int sum = 0;
        for (int ele : arr) {
            sum += ele / divisior;
            if (ele % divisior != 0) {
                sum++;  // add extra if remainder exists
            }
        }
        return sum;
    }
}

