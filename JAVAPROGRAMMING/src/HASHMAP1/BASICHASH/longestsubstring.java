package HASHMAP1.BASICHASH;

import java.util.HashMap;
import java.util.HashSet;

public class longestsubstring {
    int longestUniqueSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int i=0, j=0 , maxlen=1;
        while(j<s.length()){
            char ch=s.charAt(j);
            if(!set.contains(ch)){
                set.add(ch);
                j++;
            }
            else{
                int len=j-i;
                maxlen=Math.max(maxlen,len);
                while(s.charAt(i)!=s.charAt(j)) {
                    set.remove(s.charAt(i));
                    i++;
                }
                i++;
                j++;
            }
        }
        int len=j-i;
        maxlen=Math.max(maxlen,len);
        return maxlen;
    }
}
