// LeetCode 392. Is Subsequence
// URL: https://leetcode.com/problems/is-subsequence/
// Difficulty: Easy | Language: java
// Runtime: 2 ms | Memory: 43 MB | Submitted: 2026-01-31

class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0 , j = 0;
        while(i < s.length() && j < t.length()){
            if(s.charAt(i)==t.charAt(j)) i++;
            j++;
        }
        return i==s.length();
    }
}
