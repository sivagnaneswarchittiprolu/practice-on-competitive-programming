// LeetCode 485. Max Consecutive Ones
// URL: https://leetcode.com/problems/max-consecutive-ones/
// Difficulty: Easy | Language: java
// Runtime: 3 ms | Memory: 52.3 MB | Submitted: 2026-01-04

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int cur = 0 ;
        for(int i : nums){
            if(i==1){
                cur++;
                max = Math.max(max,cur);
            }
            else cur=0;
        }
        return max;
        
    }
}
