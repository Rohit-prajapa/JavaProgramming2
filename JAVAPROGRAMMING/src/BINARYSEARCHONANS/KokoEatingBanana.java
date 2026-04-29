package BINARYSEARCHONANS;

public class KokoEatingBanana {
    public int kokoEat(int[] arr, int k) {
        int max=Integer.MIN_VALUE;
        for(int ele:arr){
            max=Math.max(max,ele);
        }
        int lo=1, hi=max, speed=-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(hours(mid,arr)<=k) {
                hi = mid - 1;
                speed=mid;
            }
            else lo=mid+1;
        }
        return speed;
    }

    private int hours(int speeds, int[] arr) {
        int h=0;
        for(int ele:arr){
            if(ele%speeds==0) h+=ele/speeds;
            else h+=1+(ele/speeds);
    }
        return h;
}
}
