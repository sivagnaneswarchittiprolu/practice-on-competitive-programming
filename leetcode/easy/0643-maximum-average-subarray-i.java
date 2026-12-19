// LeetCode 643. Maximum Average Subarray I
// URL: https://leetcode.com/problems/maximum-average-subarray-i/
// Difficulty: Easy | Language: java
// Runtime: 4 ms | Memory: 69.6 MB | Submitted: 2026-07-11

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0 ;
        double max = 0 ;
        for(int i = 0 ; i < k ; i++){
            sum+=nums[i];
        }
        max = (double)sum/k;
        for(int i = k ; i < nums.length ; i++){
            sum+=nums[i];
            sum-=nums[i-k];
            max = Math.max(max,(double)sum/k);
        }
        return max;
    }
}
