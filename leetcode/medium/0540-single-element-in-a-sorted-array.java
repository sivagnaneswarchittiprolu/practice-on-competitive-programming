// LeetCode 540. Single Element in a Sorted Array
// URL: https://leetcode.com/problems/single-element-in-a-sorted-array/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 53 MB | Submitted: 2026-07-10

class Solution {
    public int singleNonDuplicate(int[] nums) {
        int sum = 0 ;
        for(int i : nums){
            sum^=i;
        }
        return sum;
    }
}
