import java.util.*;
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> mp1 = new LinkedHashMap<>();
        Map<Character, Integer> mp2 = new LinkedHashMap<>();

        for(int i=0; i<ransomNote.length(); i++){
            char ch= ransomNote.charAt(i);
            mp1.put(ch, mp1.getOrDefault(ch, 0)+1);
        }

        for(int i=0; i<magazine.length(); i++){
            char ch= magazine.charAt(i);
            mp2.put(ch, mp2.getOrDefault(ch, 0)+1);
        }

        for (char ch : mp1.keySet()) {
            if (mp2.getOrDefault(ch, 0) < mp1.get(ch)) {
                return false;
            }
        }

        return true;
    }
}