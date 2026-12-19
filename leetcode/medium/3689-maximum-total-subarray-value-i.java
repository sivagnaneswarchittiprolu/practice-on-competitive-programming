// LeetCode 3689. Maximum Total Subarray Value I
// URL: https://leetcode.com/problems/maximum-total-subarray-value-i/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 62.1 MB | Submitted: 2026-06-09

class Solution {
    public long maxTotalValue(int[] nums, int k) {
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;
        for(int i : nums){
            min = Math.min(min,i);
            max = Math.max(max,i);
        }
        return (long)(max-min)*k;
    }
}
