// LeetCode 242. Valid Anagram
// URL: https://leetcode.com/problems/valid-anagram/
// Difficulty: Easy | Language: java
// Runtime: 14 ms | Memory: 46.4 MB | Submitted: 2026-05-17

class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> map = new HashMap<>();
        Map<Character,Integer> map1 = new HashMap<>();
        for(char i : s.toCharArray()){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(char i : t.toCharArray()){
            map1.put(i,map1.getOrDefault(i,0)+1);
        }
        return map1.equals(map);
    }
}
