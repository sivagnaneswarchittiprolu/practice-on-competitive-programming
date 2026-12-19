// LeetCode 1458. Max Dot Product of Two Subsequences
// URL: https://leetcode.com/problems/max-dot-product-of-two-subsequences/
// Difficulty: Hard | Language: java
// Runtime: 6 ms | Memory: 46.4 MB | Submitted: 2026-01-08

class Solution {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int[][] dp = new int[n+1][m+1];
        for(int i = 0 ; i <= n ; i++){
            for(int j = 0 ; j <= m ; j++){
                dp[i][j] = -100000000;
            }
        }
        
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= m ; j++){
                int cur = nums1[i-1]*nums2[j-1];
                dp[i][j] = Math.max(cur,Math.max(cur+dp[i-1][j-1],Math.max(dp[i-1][j],dp[i][j-1])));
            }
        }
        return dp[n][m];
    }
}
