// LeetCode 1365. How Many Numbers Are Smaller Than the Current Number
// URL: https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/
// Difficulty: Easy | Language: java
// Runtime: 9 ms | Memory: 45.8 MB | Submitted: 2026-01-04

class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int arr[] = new int[nums.length];
        for(int i = 0 ; i < nums.length; i++){
            int count = 0 ;
            for(int j = 0 ; j < nums.length ; j++){
                if(nums[i]>nums[j] && i!=j) count++;
            }
            arr[i] = count;
        }
        return arr;
    }
}
