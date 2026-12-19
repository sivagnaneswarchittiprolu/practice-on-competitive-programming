// LeetCode 11. Container With Most Water
// URL: https://leetcode.com/problems/container-with-most-water/
// Difficulty: Medium | Language: java
// Runtime: 5 ms | Memory: 77.5 MB | Submitted: 2026-01-30

class Solution {
    public int maxArea(int[] nums) {
        int i = 0 , j = nums.length-1 , max =0;
        while(i<j){
            int area = Math.min(nums[i],nums[j])*(j-i);
            max = Math.max(max,area);
            if(nums[i]<nums[j]){
                i++;
            }
            else j--;
        }
        return max;
    }
}
