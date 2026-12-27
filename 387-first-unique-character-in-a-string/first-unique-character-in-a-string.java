import java.util.*;
class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> mp = new LinkedHashMap<>();
        
        for( int i=0; i<s.length(); i++){
            char ch= s.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0)+1); 
        }

        for(Map.Entry<Character, Integer> it: mp.entrySet()){
            if ( it.getValue() == 1) {
                return s.indexOf(it.getKey());
            }
        }

        return -1;
        
    }
}