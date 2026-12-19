// LeetCode 33. Search in Rotated Sorted Array
// URL: https://leetcode.com/problems/search-in-rotated-sorted-array/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 43.6 MB | Submitted: 2026-07-10

class Solution {
    public int search(int[] nums, int target) {
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i]==target) return i;
        }
        return -1;
    }
}
