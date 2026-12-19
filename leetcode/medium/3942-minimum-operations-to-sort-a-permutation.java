// LeetCode 3942. Minimum Operations to Sort a Permutation
// URL: https://leetcode.com/problems/minimum-operations-to-sort-a-permutation/
// Difficulty: Medium | Language: java
// Runtime: 5 ms | Memory: 95 MB | Submitted: 2026-05-24

class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        int idx = -1;
        int idxm = -1;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) idx = i;
            if (nums[i] == n - 1) idxm = i;
        }

        int ans = Integer.MAX_VALUE;

        boolean normal = true;

        for (int i = 0; i < n; i++) {
            if (nums[(i + 1) % n] != (nums[i] + 1) % n) {
                normal = false;
                break;
            }
        }

        if (normal) {
            ans = Math.min(ans, idx);
            ans = Math.min(ans, 2 + (n - idx) % n);

        }

        boolean reverse = true;

        for (int i = 0; i < n; i++) {
            if (nums[(i + 1) % n] != (nums[i] - 1 + n) % n) {
                reverse = false;
                break;
            }
        }

        if (reverse) {
            ans = Math.min(ans, 1 + idxm);
            ans = Math.min(ans, 1 + (n - 1 - idx));

        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
