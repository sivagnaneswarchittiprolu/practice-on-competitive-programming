// LeetCode 3010. Divide an Array Into Subarrays With Minimum Cost I
// URL: https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-i/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 45.6 MB | Submitted: 2026-02-01

class Solution {
    public int minimumCost(int[] nums) {
        int firstElement = nums[0];
      
        int smallest = 100;
        int secondSmallest = 100;
      
        for (int i = 1; i < nums.length; ++i) {
            if (nums[i] < smallest) {
                secondSmallest = smallest;
                smallest = nums[i];
            } else if (nums[i] < secondSmallest) {
                secondSmallest = nums[i];
            }
        }
      
        return firstElement + smallest + secondSmallest;
    }
}
