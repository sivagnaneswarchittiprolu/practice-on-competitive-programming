// LeetCode 704. Binary Search
// URL: https://leetcode.com/problems/binary-search/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 48.5 MB | Submitted: 2026-06-15

class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(target==nums[mid]) return mid;
            else if(target>nums[mid]) low = mid+1;
            else high = mid-1;
        }
        return -1;
    }
}
