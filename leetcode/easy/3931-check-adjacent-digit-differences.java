// LeetCode 3931. Check Adjacent Digit Differences
// URL: https://leetcode.com/problems/check-adjacent-digit-differences/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.7 MB | Submitted: 2026-05-17

class Solution {
    public boolean isAdjacentDiffAtMostTwo(String s) {
        for(int i = 1 ; i < s.length() ; i++){
            int a = s.charAt(i-1)-'0';
            int b = s.charAt(i)-'0';
            if(Math.abs(a-b)>2) return false;
        }
        return true;
    }
}
