// LeetCode 3870. Count Commas in Range
// URL: https://leetcode.com/problems/count-commas-in-range/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.7 MB | Submitted: 2026-03-15

class Solution {
    public int countCommas(int n) {
        if(n<1000) return 0;
        else if(n>=1000 ) return n-999;
        return 0;
    }
}
