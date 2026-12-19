// LeetCode 32. Longest Valid Parentheses
// URL: https://leetcode.com/problems/longest-valid-parentheses/
// Difficulty: Hard | Language: java
// Runtime: 5 ms | Memory: 46.7 MB | Submitted: 2026-06-12

class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int max_len = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    max_len = Math.max(max_len, i - stack.peek());
                }
            }
        }

        return max_len;        
    }
}
