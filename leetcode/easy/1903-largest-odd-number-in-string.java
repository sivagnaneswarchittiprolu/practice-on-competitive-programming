// LeetCode 1903. Largest Odd Number in String
// URL: https://leetcode.com/problems/largest-odd-number-in-string/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 47.2 MB | Submitted: 2026-05-17

class Solution {
    public String largestOddNumber(String num) {
        for(int i = num.length()-1 ; i>=0 ; i--){
            char ch = num.charAt(i);
            if((ch-'0')%2!=0) return num.substring(0,i+1);
        }
        return "";
    }
}
