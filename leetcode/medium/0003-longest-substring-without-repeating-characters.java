// LeetCode 3. Longest Substring Without Repeating Characters
// URL: https://leetcode.com/problems/longest-substring-without-repeating-characters/
// Difficulty: Medium | Language: java
// Runtime: 149 ms | Memory: 46.4 MB | Submitted: 2026-07-08

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int st = 0 , e = 0 ;
        Map<Character,Integer> map = new HashMap<>();
        for(e = 0 ; e < s.length() ; e++){
            char ch = s.charAt(e);
            if(map.containsKey(ch)){
                st = Math.max(st,map.get(ch)+1);
            }
            map.put(ch,e);
            System.out.print(s.substring(st,e+1)+" ");
            max = Math.max(max,e-st+1);
        }
        return max;
    }
}
