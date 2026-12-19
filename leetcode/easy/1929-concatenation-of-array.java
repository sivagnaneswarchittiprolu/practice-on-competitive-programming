// LeetCode 1929. Concatenation of Array
// URL: https://leetcode.com/problems/concatenation-of-array/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 47.3 MB | Submitted: 2026-01-04

class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int arr[] = new int[n+n];
        for(int i = 0 ; i < n+n ; i++){
            arr[i]=nums[i%n];
        }
        return arr;
    }
}
