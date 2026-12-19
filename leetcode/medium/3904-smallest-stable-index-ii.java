// LeetCode 3904. Smallest Stable Index II
// URL: https://leetcode.com/problems/smallest-stable-index-ii/
// Difficulty: Medium | Language: java
// Runtime: 6 ms | Memory: 126.9 MB | Submitted: 2026-04-19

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
