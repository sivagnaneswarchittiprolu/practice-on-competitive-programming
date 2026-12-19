// LeetCode 35. Search Insert Position
// URL: https://leetcode.com/problems/search-insert-position/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 44.8 MB | Submitted: 2026-06-15

class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;
        int ans = 0;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(target==nums[mid]) return mid;
            else if(target>nums[mid]) low = mid+1;
            else high = mid-1;
        }
        return high+1;
    }
}
