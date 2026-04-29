package HASHMAP1.BASICHASH;

import java.util.HashSet;

public class countDistintElement {
        static int distinct(int arr[]) {
            HashSet<Integer> set =new HashSet<>();
            for(int ele:arr) set.add(ele);
            return set.size();
        }

        }
