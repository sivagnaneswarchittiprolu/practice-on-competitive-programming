// LeetCode 231. Power of Two
// URL: https://leetcode.com/problems/power-of-two/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.6 MB | Submitted: 2026-03-20

class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n<=0) return false;
        return (n&(n-1))==0;
    }
}
