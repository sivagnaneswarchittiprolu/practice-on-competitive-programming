// LeetCode 3857. Minimum Cost to Split into Ones
// URL: https://leetcode.com/problems/minimum-cost-to-split-into-ones/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 42.6 MB | Submitted: 2026-03-01

class Solution {
    public int minCost(int n) {
        // n--;
        int cost = (n*(n-1))/2 ;
        return cost;
    }
}
