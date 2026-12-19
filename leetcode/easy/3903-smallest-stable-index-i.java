// LeetCode 3903. Smallest Stable Index I
// URL: https://leetcode.com/problems/smallest-stable-index-i/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 46.6 MB | Submitted: 2026-04-19

class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int pre[] = new int[n];
        int suf[] = new int[n];
        int max = Integer.MIN_VALUE;
        int ret = Integer.MAX_VALUE;
        for(int i = 0 ; i < n ; i++){
            max = Math.max(max,nums[i]);
            pre[i] = max;
            // System.out.println(pre[i]);
        }
        int min = Integer.MAX_VALUE;
        for(int i = n-1 ; i >= 0 ; i--){
            min = Math.min(min,nums[i]);
            suf[i] = min;
            // System.out.println(suf[i]);
        }
        for(int i = 0 ; i < n ; i++){
            if(pre[i]-suf[i]<=k){
                ret = Math.min(ret,i);
            }
        }
        return ret==Integer.MAX_VALUE ? -1 : ret;
    }
}
