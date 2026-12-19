// LeetCode 34. Find First and Last Position of Element in Sorted Array
// URL: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 48.1 MB | Submitted: 2026-02-10

class Solution {
    int firstOccurence(int[] nums,int target){
        int low = 0 ;
        int high = nums.length-1;
        int ans = -1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]==target){
                ans = mid;
                high = mid - 1;
            }
            else if(nums[mid]<target){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return ans;
    }
    int lastOccurence(int[] nums,int target){
        int low = 0 ;
        int high = nums.length-1;
        int ans = -1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]==target){
                ans = mid;
                low = mid + 1;
            }
            else if(nums[mid]<target){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int fo = firstOccurence(nums,target);
        int lo = lastOccurence(nums,target);
        return new int[]{fo,lo};
    }
}
