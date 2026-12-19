// LeetCode 1470. Shuffle the Array
// URL: https://leetcode.com/problems/shuffle-the-array/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 46.6 MB | Submitted: 2026-01-04

class Solution {
    public int[] shuffle(int[] nums, int n) {
        int arr[] = new int[2*n];
        int s = 0 ;
        for(int i = 0 ; i < n ; i++){
            arr[s] = nums[i];
            arr[s+1] = nums[n+i];
            s+=2;
        }
        return arr;
    }
}
