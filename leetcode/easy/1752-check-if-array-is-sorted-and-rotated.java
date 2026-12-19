// LeetCode 1752. Check if Array Is Sorted and Rotated
// URL: https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/
// Difficulty: Easy | Language: java
// Runtime: 12 ms | Memory: 43.2 MB | Submitted: 2026-10-20

class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        int low = 0 ;
        for(int i = 1 ; i < n ; i++){
            if(nums[i-1]>nums[i]){
                low = i;
            }
        }
        boolean b1 = true;
        boolean b2 = true;
        boolean b3 = true;
        for(int i = low ; i < n-1 ; i++){
            if(nums[i]>nums[i+1]) b1 = false;
            System.out.println(i);
        }
        for(int i = 0 ; i < low-1 ; i++){
            if(nums[i]>nums[i+1]) b2 = false;
            System.out.println(i);
        }
        if(low!=0){
            b3 = nums[n-1]<=nums[0];
        }
        return b1 & b2 & b3;
    }
}
