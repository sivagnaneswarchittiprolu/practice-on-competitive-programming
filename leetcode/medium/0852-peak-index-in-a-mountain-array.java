// LeetCode 852. Peak Index in a Mountain Array
// URL: https://leetcode.com/problems/peak-index-in-a-mountain-array/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 80 MB | Submitted: 2026-07-11

class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low = 0;
        int high = arr.length - 1 ;
        int mid = (low + high)/2;
        while (low <= high) {
            mid = (low + high)/2;
            if(arr[mid-1] < arr[mid] && arr[mid] > arr[mid+1]){
                return mid;
            }
            else if(arr[mid-1] < arr[mid] && arr[mid] < arr[mid+1]){
                low = mid;
            }
            else {
                high = mid;
            }
        }
        return mid;
    }
}
