// LeetCode 1614. Maximum Nesting Depth of the Parentheses
// URL: https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 42.7 MB | Submitted: 2026-05-17

class Solution {
    public int maxDepth(String s) {
        int count = 0;
        int max = 0;
        for(char i : s.toCharArray()){
            if(i=='(') count++;
            max = Math.max(count,max);
            if(i==')') count--;
        }
        return max;
    }
}
