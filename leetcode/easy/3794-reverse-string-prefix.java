// LeetCode 3794. Reverse String Prefix
// URL: https://leetcode.com/problems/reverse-string-prefix/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 44.8 MB | Submitted: 2026-01-03

class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder sb = new StringBuilder();
        for(int i = k-1; i >=0 ; i--){
            sb.append(s.charAt(i));
        }
        for(int i = k; i < s.length() ; i++){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}
