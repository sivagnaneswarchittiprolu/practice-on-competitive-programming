// LeetCode 1. Two Sum
// URL: https://leetcode.com/problems/two-sum/
// Difficulty: Easy | Language: java
// Runtime: 68 ms | Memory: 44.8 MB | Submitted: 2024-08-20

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        for (int i = 0 ; i < nums.length ; i++){
            for (int j = 1 ; j < nums.length ; j++){
                if (nums[i]+nums[j] == target && i!=j){
                    arr[0]=i;
                    arr[1]=j;
                }
            }
        }
        return arr;
    }
}
