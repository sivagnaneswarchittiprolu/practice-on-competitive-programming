// LeetCode 977. Squares of a Sorted Array
// URL: https://leetcode.com/problems/squares-of-a-sorted-array/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 47.3 MB | Submitted: 2026-07-07

class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        
        int left = 0;
        int right = n - 1;
        
        // Fill the new array from the back (largest to smallest)
        for (int j = n - 1; j >= 0; j--) {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) {
                arr[j] = nums[left] * nums[left];
                left++; // Move the left pointer inward
            } else {
                arr[j] = nums[right] * nums[right];
                right--; // Move the right pointer inward
            }
        }
        
        return arr;
    }
}
