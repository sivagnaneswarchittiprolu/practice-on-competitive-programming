// LeetCode 3788. Maximum Score of a Split
// URL: https://leetcode.com/problems/maximum-score-of-a-split/
// Difficulty: Medium | Language: java
// Runtime: 5 ms | Memory: 128.7 MB | Submitted: 2025-12-28

class Solution {
    public long maximumScore(int[] nums) {
        long ans = Integer.MIN_VALUE ;
        int n = nums.length;
        long p[] = new long[n];
        long s[] = new long[n];
        p[0] = nums[0];
        for(int i = 1 ; i < n ; i++){
            p[i] = nums[i]+p[i-1];
        }
        s[n-1] = nums[n-1];
        for (int i = n-2; i >= 0; i--) {
            s[i] = Math.min(nums[i], s[i+1]);
        }
        for(int i = 0 ; i < n-1 ; i++){
            long score = p[i] - s[i+1];
            ans = Math.max(score,ans);
        }
        return ans;
    }
}
