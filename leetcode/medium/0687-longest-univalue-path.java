// LeetCode 687. Longest Univalue Path
// URL: https://leetcode.com/problems/longest-univalue-path/
// Difficulty: Medium | Language: java
// Runtime: 2 ms | Memory: 49 MB | Submitted: 2026-07-12

class Solution {
    int maxlen = 0;

    private int[] dfs(TreeNode root) {
        if (root == null) return new int[]{-1001, 0};

        if (root.left == null && root.right == null) {
            return new int[]{root.val, 0};
        }

        int[] left = dfs(root.left);
        int[] right = dfs(root.right);

        int L = left[0], count1 = left[1];
        int R = right[0], count2 = right[1];

        if (L == root.val && R == root.val) {
            int count = count1 + count2 + 2;
            maxlen = Math.max(maxlen, count);
            return new int[]{root.val, Math.max(count1 + 1, count2 + 1)};
        }
        else if (L == root.val) {
            maxlen = Math.max(maxlen, count1 + 1);
            return new int[]{root.val, count1 + 1};
        }
        else if (R == root.val) {
            maxlen = Math.max(maxlen, count2 + 1);
            return new int[]{root.val, count2 + 1};
        }

        return new int[]{root.val, 0};
    }

    public int longestUnivaluePath(TreeNode root) {
        if (root == null) return 0;
        dfs(root);
        return maxlen;
    }
}
