// LeetCode 2574. Left and Right Sum Differences
// URL: https://leetcode.com/problems/left-and-right-sum-differences/
// Difficulty: Easy | Language: java
// Runtime: 2 ms | Memory: 46.6 MB | Submitted: 2026-06-06

class Solution {
    public int[] leftRightDifference(int[] nums) {
        int rightSum = 0;

        for (int num : nums) {
            rightSum += num;
        }

        int leftSum = 0;
        int[] result = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            rightSum -= nums[i];
            result[i] = Math.abs(leftSum - rightSum);
            leftSum += nums[i];
        }

        return result;
    }
}
