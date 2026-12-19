// LeetCode 628. Maximum Product of Three Numbers
// URL: https://leetcode.com/problems/maximum-product-of-three-numbers/
// Difficulty: Easy | Language: java
// Runtime: 15 ms | Memory: 48.1 MB | Submitted: 2026-07-26

class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return Math.max(nums[0]*nums[1]*nums[nums.length-1],nums[n-2]*nums[n-3]*nums[n-1]);
    }
}
