// LeetCode 3932. Count K-th Roots in a Range
// URL: https://leetcode.com/problems/count-k-th-roots-in-a-range/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 42.8 MB | Submitted: 2026-05-17

class Solution {
    public int countKthRoots(int l, int r, int k) {
        if(k==1) return r-l+1;
        long left = (long)Math.ceil(Math.pow(l,1.0/k)-1e-10);
        long right = (long)Math.floor(Math.pow(r,1.0/k)+1e-10);
        return (int)Math.max(0,right-left+1);
    }
}
