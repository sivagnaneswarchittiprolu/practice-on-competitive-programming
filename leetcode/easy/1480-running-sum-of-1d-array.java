// LeetCode 1480. Running Sum of 1d Array
// URL: https://leetcode.com/problems/running-sum-of-1d-array/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 44.3 MB | Submitted: 2025-12-14

class Solution {
    public int[] runningSum(int[] nums) {
        for(int i = 1 ; i < nums.length ; i++){
            nums[i] = nums[i-1] + nums[i];
        }
        return nums;
    }
}
