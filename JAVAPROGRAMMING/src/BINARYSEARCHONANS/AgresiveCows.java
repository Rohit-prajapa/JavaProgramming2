import java.util.*;

public class AgresiveCows{
    public int aggressiveCows(int[] arr, int k) {
        Arrays.sort(arr);

        int min = arr[0];
        int max = arr[arr.length - 1];

        int lo = 1, hi = max - min, ans = -1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (mindist(mid, arr) >= k) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }

    private int mindist(int dist, int[] arr) {
        int cows = 1;
        int lastPos = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - lastPos >= dist) {
                cows++;
                lastPos = arr[i];
            }
        }
        return cows;
    }
}