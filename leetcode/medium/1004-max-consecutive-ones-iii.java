// LeetCode 1004. Max Consecutive Ones III
// URL: https://leetcode.com/problems/max-consecutive-ones-iii/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 52.2 MB | Submitted: 2026-02-06

class Solution {
    public int longestOnes(int[] nums, int k) {
        int max = 0 ;
        int zeros = 0 ;
        int s = 0,e = 0;
        while(e < nums.length){
            if(nums[e]==0) zeros++;
            while(zeros>k){
                if(nums[s]==0){
                    zeros--;
                }
                s++;
            }
            e++;
            max = Math.max(max,e-s);
        }
        return max;
    }
}
