// LeetCode 796. Rotate String
// URL: https://leetcode.com/problems/rotate-string/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 43.3 MB | Submitted: 2026-05-17

class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()) return false;
        s = s+s;
        int n = goal.length();
        for(int i = 0 ; i < s.length()-n ; i++){
            if(s.substring(i,i+n).equals(goal)) return true;
            // System.out.println(s.substring(i,))
        }
        return false;
    }
}
