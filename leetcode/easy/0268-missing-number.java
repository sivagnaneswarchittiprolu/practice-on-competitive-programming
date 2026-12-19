// LeetCode 268. Missing Number
// URL: https://leetcode.com/problems/missing-number/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 47.1 MB | Submitted: 2026-05-09

class Solution {
    public int missingNumber(int[] nums) {
        int sum = 0 ;
        int n = nums.length;
        for(int i : nums) sum+=i;
        return (n*(n+1)/2) - sum;
    }
}
