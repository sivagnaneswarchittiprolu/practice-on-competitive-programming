// LeetCode 713. Subarray Product Less Than K
// URL: https://leetcode.com/problems/subarray-product-less-than-k/
// Difficulty: Medium | Language: java
// Runtime: 2 ms | Memory: 48.1 MB | Submitted: 2026-07-08

class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count = 0 ;
        long pro = 1 ;
        int s = 0; 
        for(int e = 0 ; e < nums.length ; e++){
            pro *= nums[e];
            while(pro>=k){
                pro/=nums[s++];
            }
            count+=e-s+1;
        }
        return count;
    }
}
