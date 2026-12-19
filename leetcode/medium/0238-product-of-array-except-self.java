// LeetCode 238. Product of Array Except Self
// URL: https://leetcode.com/problems/product-of-array-except-self/
// Difficulty: Medium | Language: java
// Runtime: 2 ms | Memory: 72.2 MB | Submitted: 2025-12-15

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ret = new int[nums.length];
        ret[0] = 1;
        for(int i = 1; i<nums.length;i++){
           ret[i] = ret[i-1] * nums[i-1];
        }
        int right = 1;
        for(int i = nums.length-1;i>=0;i--){
            ret[i] *= right;
            right*=nums[i];
        }
        return ret;
    }
}
