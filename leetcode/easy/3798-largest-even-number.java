// LeetCode 3798. Largest Even Number
// URL: https://leetcode.com/problems/largest-even-number/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 44.2 MB | Submitted: 2026-01-04

class Solution {
    public String largestEven(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        // if(s.charAt())
        for(int i = n-1 ; i>=0 ; i--){
            int num = s.charAt(i) - '0';
            // System.out.print(num+" ");
            if(num==2) return sb.toString();
            if(num%2!=0){
                sb.deleteCharAt(i);
            }
        }
        return sb.toString();
    }
}
