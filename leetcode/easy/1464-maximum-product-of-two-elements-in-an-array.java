// LeetCode 1464. Maximum Product of Two Elements in an Array
// URL: https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
// Difficulty: Easy | Language: java
// Runtime: 7 ms | Memory: 45.3 MB | Submitted: 2026-08-02

class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return Math.max((nums[n-1]-1)*(nums[n-2]-1),(nums[0]-1)*(nums[1]-1));
    }
}
