// LeetCode 724. Find Pivot Index
// URL: https://leetcode.com/problems/find-pivot-index/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 47.4 MB | Submitted: 2025-12-14

class Solution {
    public int pivotIndex(int[] nums) {
       int n = nums.length;
       int pre[] = new int[n];
       int suf[] = new int[n];
       pre[0] = 0 ;
       suf[n-1] = 0 ;
       int ans = -1 ;
       for(int i = 1 ; i < n ; i++){
        pre[i] = nums[i-1] + pre[i-1];
        suf[n-i-1] = suf[n-i] + nums[n-i];
       }
       for(int i = 0 ; i < n ; i++){
        if(suf[i] == pre[i]) return i;
        // System.out.println(suf[i] +" "+pre[i]);
       }
       return -1;
    }
}
