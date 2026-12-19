// LeetCode 53. Maximum Subarray
// URL: https://leetcode.com/problems/maximum-subarray/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 77.3 MB | Submitted: 2026-03-18

class Solution {
    public int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int sum =0 ;
        for(int i : nums){
            sum+=i;
            max = Math.max(max,sum);
            if(sum<0) sum = 0;
        }
        return max;
    }
}
