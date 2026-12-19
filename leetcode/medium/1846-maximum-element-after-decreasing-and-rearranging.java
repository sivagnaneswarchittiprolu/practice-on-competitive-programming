// LeetCode 1846. Maximum Element After Decreasing and Rearranging
// URL: https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 77.5 MB | Submitted: 2026-06-28

class Solution {
    private static final int[] freq = new int[100005];
    public int maximumElementAfterDecrementingAndRearranging(int[] A) {
        int n = A.length;
        for (int x : A)
            freq[Math.min(x, n)]++;

        int res = 1;
        for (int i = 2; i <= n; i++)
            res = Math.min(res + freq[i], i);

        for (int i = 0; i <= n; i++)
            freq[i] = 0;

        return res;
    }
}
