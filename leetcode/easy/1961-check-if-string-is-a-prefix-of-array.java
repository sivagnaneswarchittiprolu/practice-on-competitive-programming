// LeetCode 1961. Check If String Is a Prefix of Array
// URL: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.4 MB | Submitted: 2026-12-19

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = "";
        for(String word : words){
            str+=word;
            if(str.equals(s)) return true;
            if(str.length()>s.length()) return false;
        }
        return false;
    }
}
