// LeetCode 26. Remove Duplicates from Sorted Array
// URL: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 46.8 MB | Submitted: 2026-05-10

class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int p1 = 0;
        int p2 = 0;
        while(p2<n && p1<n){
            if(nums[p1]!=nums[p2]){
                nums[p1+1] = nums[p2];
                p1++;
            }
            p2++;
        }
        return p1+1;
    }
}
