// LeetCode 1848. Minimum Distance to the Target Element
// URL: https://leetcode.com/problems/minimum-distance-to-the-target-element/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 44.9 MB | Submitted: 2026-04-13

class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int min = Integer.MAX_VALUE;
        int n = nums.length;
        for(int i = 0 ; i <= nums.length/2 ; i++){
            if(nums[i]==target){
                int ab = Math.abs(i-start);
                min = Math.min(min,ab);
            }
            if(nums[n-i-1]==target){
                int abc = Math.abs(n-i-1-start);
                min = Math.min(min,abc);
            }
        }
        return min;
    }
}
