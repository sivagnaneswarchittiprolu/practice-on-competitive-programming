// LeetCode 2256. Minimum Average Difference
// URL: https://leetcode.com/problems/minimum-average-difference/
// Difficulty: Medium | Language: java
// Runtime: 8 ms | Memory: 91.7 MB | Submitted: 2026-12-08

class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalsum = 0;
        for(int i : nums) totalsum+=i;
        int n = nums.length;
        long cursum = 0;
        int idx = 0;
        long min = Integer.MAX_VALUE;
        for(int i = 0 ; i < n ; i++){
            cursum+=nums[i];
            long diff = 0;
            if(n-i-1>0) diff = (cursum/(i+1))-((totalsum-cursum)/(n-i-1));
            else diff = (cursum/(i+1))-((totalsum-cursum));
            diff = Math.abs(diff);
            if(diff<min){
                idx = i;
                min = diff;
            }
        }
        return idx;
    }
}
