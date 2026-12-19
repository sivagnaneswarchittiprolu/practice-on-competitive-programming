// LeetCode 4. Median of Two Sorted Arrays
// URL: https://leetcode.com/problems/median-of-two-sorted-arrays/
// Difficulty: Hard | Language: java
// Runtime: 7 ms | Memory: 49.3 MB | Submitted: 2026-07-10

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int a = nums1.length;
        int b = nums2.length;
        int[] nums = new int[a+b];
        for(int i=0;i<a;i++){
            nums[i] = nums1[i];
        }
        for(int i=0;i<b;i++){
            nums[i+a] = nums2[i];
        }
        int mid = nums.length/2 ;
        Arrays.sort(nums);
        if ((a+b) % 2 == 0){
            return (nums[mid] + nums[mid - 1]) / 2.0 ;
        }
        else{
            return nums[mid];
        }
        
    }
}
